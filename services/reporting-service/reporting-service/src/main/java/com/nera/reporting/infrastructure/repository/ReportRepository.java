// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/infrastructure/repository/ReportRepository.java
package com.nera.reporting.infrastructure.repository;

import com.nera.reporting.domain.model.Report;
import com.nera.reporting.domain.model.ReportStatus;
import com.nera.reporting.domain.model.ReportType;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository pour l'accès aux données des rapports
 */
@ApplicationScoped
public class ReportRepository implements PanacheRepositoryBase<Report, UUID> {

    /**
     * Trouve tous les rapports d'une entreprise
     */
    public List<Report> findByCompanyId(UUID companyId) {
        return list("companyId", companyId);
    }

    /**
     * Trouve tous les rapports d'un utilisateur
     */
    public List<Report> findByUserId(UUID userId) {
        return list("userId", userId);
    }

    /**
     * Trouve les rapports par statut
     */
    public List<Report> findByStatus(ReportStatus status) {
        return list("status", status);
    }

    /**
     * Trouve les rapports par type
     */
    public List<Report> findByType(ReportType type) {
        return list("type", type);
    }

    /**
     * Trouve les rapports d'une entreprise par type
     */
    public List<Report> findByCompanyIdAndType(UUID companyId, ReportType type) {
        return list("companyId = ?1 and type = ?2", companyId, type);
    }

    /**
     * Trouve les rapports en attente (à traiter)
     */
    public List<Report> findPendingReports() {
        return list("status", ReportStatus.PENDING);
    }

    /**
     * Trouve un rapport par son ID
     */
    public Optional<Report> findByIdOptional(UUID id) {
        return find("id", id).firstResultOptional();
    }

    /**
     * Compte les rapports par statut
     */
    public long countByStatus(ReportStatus status) {
        return count("status", status);
    }

    /**
     * Liste les N derniers rapports d'une entreprise
     */
    public List<Report> findRecentByCompany(UUID companyId, int limit) {
        return find("companyId = ?1 ORDER BY createdAt DESC", companyId)
                .page(0, limit)
                .list();
    }
}