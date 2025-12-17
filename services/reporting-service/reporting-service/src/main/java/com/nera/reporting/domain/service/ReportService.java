// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/service/ReportService.java
// ═══════════════════════════════════════════════════════════════
package com.nera.reporting.domain.service;

import com.nera.reporting.api.dto.CreateReportRequest;
import com.nera.reporting.domain.exception.ReportNotFoundException;
import com.nera.reporting.domain.mapper.ReportMapper;
import com.nera.reporting.domain.model.Report;
import com.nera.reporting.domain.model.ReportStatus;
import com.nera.reporting.domain.model.ReportType;
import com.nera.reporting.infrastructure.pdf.PdfGenerator;
import com.nera.reporting.infrastructure.repository.ReportRepository;
import com.nera.reporting.infrastructure.storage.StorageService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Service métier pour la gestion des rapports
 */
@ApplicationScoped
public class ReportService {

    private static final Logger LOG = Logger.getLogger(ReportService.class);

    @Inject
    ReportRepository reportRepository;

    @Inject
    ReportMapper reportMapper;

    @Inject
    PdfGenerator pdfGenerator;

    @Inject
    StorageService storageService;

    /**
     * Crée un nouveau rapport
     */
    @Transactional
    public Report createReport(CreateReportRequest request) {
        LOG.infof("📊 Creating %s report for company %s", request.type, request.companyId);

        Report report = reportMapper.toEntity(request);
        reportRepository.persist(report);

        LOG.infof("✅ Report created with ID: %s", report.getId());
        return report;
    }

    /**
     * Récupère un rapport par son ID
     */
    public Report getReportById(UUID id) {
        return reportRepository.findByIdOptional(id)
                .orElseThrow(() -> new ReportNotFoundException("Report not found with ID: " + id));
    }

    /**
     * Récupère tous les rapports
     */
    public List<Report> getAllReports() {
        return reportRepository.listAll();
    }

    /**
     * Récupère les rapports d'une entreprise
     */
    public List<Report> getReportsByCompany(UUID companyId) {
        LOG.debugf("Fetching reports for company: %s", companyId);
        return reportRepository.findByCompanyId(companyId);
    }

    /**
     * Récupère les rapports d'un utilisateur
     */
    public List<Report> getReportsByUser(UUID userId) {
        LOG.debugf("Fetching reports for user: %s", userId);
        return reportRepository.findByUserId(userId);
    }

    /**
     * Récupère les rapports par statut
     */
    public List<Report> getReportsByStatus(ReportStatus status) {
        LOG.debugf("Fetching reports with status: %s", status);
        return reportRepository.findByStatus(status);
    }

    /**
     * Récupère les rapports par type
     */
    public List<Report> getReportsByType(ReportType type) {
        LOG.debugf("Fetching reports of type: %s", type);
        return reportRepository.findByType(type);
    }

    /**
     * Lance la génération d'un rapport (synchrone pour MVP)
     * Dans une version production, ceci serait asynchrone avec un pool de threads
     */
    @Transactional
    public void scheduleReportGeneration(UUID reportId) {
        // On recharge le rapport depuis la base pour avoir une entité MANAGÉE par l'EntityManager
        Report report = getReportById(reportId);

        LOG.infof("🚀 Scheduling generation for report %s", report.getId());

        try {
            // Marquer comme en cours de génération
            report.markAsGenerating();

            // Générer le PDF
            LOG.infof("🔨 Generating PDF for report %s", report.getId());
            byte[] pdfBytes = pdfGenerator.generate(report);

            // Stocker le fichier
            String fileName = buildPdfFileName(report);
            LOG.infof("💾 Storing PDF: %s (%d bytes)", fileName, pdfBytes.length);
            String storagePath = storageService.store(report.getId(), fileName, pdfBytes);

            // Marquer comme terminé
            report.markAsCompleted(storagePath, fileName, (long) pdfBytes.length);

            LOG.infof("✅ Report %s generated successfully!", report.getId());

        } catch (Exception e) {
            LOG.errorf(e, "❌ Failed to generate report %s", report.getId());

            // Marquer comme échoué
            report.markAsFailed(e.getMessage());

            // Propager l'exception
            throw e;
        }
    }

    /**
     * Charge le PDF d'un rapport
     */
    public byte[] loadReportPdf(Report report) {
        if (!report.isCompleted()) {
            throw new IllegalStateException(
                    "Report is not completed yet. Current status: " + report.getStatus()
            );
        }

        LOG.infof("📥 Loading PDF for report %s", report.getId());
        return storageService.load(report.getFilePath());
    }

    /**
     * Supprime un rapport et son fichier
     */
    @Transactional
    public void deleteReport(UUID id) {
        Report report = getReportById(id);

        // Supprimer le fichier physique s'il existe
        if (report.getFilePath() != null) {
            LOG.infof("🗑️  Deleting file: %s", report.getFilePath());
            storageService.delete(report.getFilePath());
        }

        // Supprimer l'entité
        reportRepository.delete(report);
        LOG.infof("✅ Report %s deleted successfully", id);
    }

    /**
     * Construit le nom du fichier PDF
     */
    private String buildPdfFileName(Report report) {
        String timestamp = LocalDateTime.now().toString()
                .replace(":", "-")
                .substring(0, 19);

        return String.format("NERA_%s_%s_%s.pdf",
                report.getType(),
                report.getId().toString().substring(0, 8),
                timestamp
        );
    }

    /**
     * Compte le nombre total de rapports
     */
    public long countReports() {
        return reportRepository.count();
    }

    /**
     * Compte les rapports par statut
     */
    public long countByStatus(ReportStatus status) {
        return reportRepository.countByStatus(status);
    }

    /**
     * Récupère les N derniers rapports d'une entreprise
     */
    public List<Report> getRecentReports(UUID companyId, int limit) {
        return reportRepository.findRecentByCompany(companyId, limit);
    }
}