package com.nera.reporting.api;

import com.nera.reporting.api.dto.CreateReportRequest;
import com.nera.reporting.api.dto.ReportListResponse;
import com.nera.reporting.api.dto.ReportResponse;
import com.nera.reporting.domain.mapper.ReportMapper;
import com.nera.reporting.domain.model.Report;
import com.nera.reporting.domain.service.ReportService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;
import java.util.UUID;

/**
 * Ressource REST principale pour la gestion des rapports.
 *
 * Endpoints principaux (checklist DEV 5) :
 * - POST  /api/v1/reports/generate        → créer + générer un rapport
 * - GET   /api/v1/reports/{id}/status     → consulter le statut
 * - GET   /api/v1/reports/{id}/download   → télécharger le PDF
 */
@Path("/api/v1/reports")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Reports", description = "Gestion des rapports NERA (génération, statut, téléchargement)")
public class ReportingResource {

    @Inject
    ReportService reportService;

    @Inject
    ReportMapper reportMapper;

    /**
     * Crée et génère un nouveau rapport.
     */
    @POST
    @Path("/generate")
    @Operation(
            summary = "Génère un rapport",
            description = "Crée un rapport pour une entreprise et lance immédiatement la génération du PDF."
    )
    public Response generateReport(@Valid CreateReportRequest request) {
        // 1) Créer l'entité
        Report report = reportService.createReport(request);

        // 2) Générer le PDF (synchrone pour le MVP) en utilisant l'ID
        reportService.scheduleReportGeneration(report.getId());

        // 3) Récupérer la version mise à jour (COMPLETED) et retourner le DTO
        Report updated = reportService.getReportById(report.getId());
        ReportResponse response = reportMapper.toResponse(updated);
        return Response.status(Response.Status.CREATED)
                .entity(response)
                .build();
    }

    /**
     * Récupère le statut d'un rapport.
     */
    @GET
    @Path("/{id}/status")
    @Operation(
            summary = "Statut d'un rapport",
            description = "Retourne le statut courant d'un rapport (PENDING, GENERATING, COMPLETED, FAILED)."
    )
    public Response getReportStatus(@PathParam("id") UUID id) {
        Report report = reportService.getReportById(id);
        ReportResponse response = reportMapper.toResponse(report);
        return Response.ok(response).build();
    }

    /**
     * Télécharge le PDF d'un rapport terminé.
     */
    @GET
    @Path("/{id}/download")
    @Produces("application/pdf")
    @Operation(
            summary = "Télécharge un rapport PDF",
            description = "Télécharge le fichier PDF généré pour un rapport COMPLETED."
    )
    public Response downloadReport(@PathParam("id") UUID id) {
        Report report = reportService.getReportById(id);
        byte[] pdfBytes = reportService.loadReportPdf(report);

        return Response.ok(pdfBytes)
                .header("Content-Disposition",
                        "attachment; filename=\"" + report.getFileName() + "\"")
                .build();
    }

    /**
     * (Bonus) Liste les rapports, éventuellement filtrés par entreprise.
     * Utile pour tester rapidement dans Swagger.
     */
    @GET
    @Operation(
            summary = "Liste des rapports",
            description = "Retourne la liste des rapports, optionnellement filtrée par companyId."
    )
    public ReportListResponse listReports(@QueryParam("companyId") UUID companyId) {
        List<Report> reports = (companyId != null)
                ? reportService.getReportsByCompany(companyId)
                : reportService.getAllReports();

        List<ReportResponse> dtos = reports.stream()
                .map(reportMapper::toResponse)
                .toList();

        return new ReportListResponse(dtos);
    }
}
