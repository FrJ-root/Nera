// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/domain/mapper/ReportMapper.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.domain.mapper;

import com.nera.reporting.api.dto.CreateReportRequest;
import com.nera.reporting.api.dto.ReportResponse;
import com.nera.reporting.domain.model.Report;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Mapper pour convertir entre entités et DTOs
 */
@ApplicationScoped
public class ReportMapper {

    /**
     * Convertit une requête de création en entité Report
     */
    public Report toEntity(CreateReportRequest request) {
        return new Report(
                request.companyId,
                request.userId,
                request.type,
                request.format
        );
    }

    /**
     * Convertit une entité Report en DTO de réponse
     */
    public ReportResponse toResponse(Report report) {
        ReportResponse response = new ReportResponse();
        response.id = report.getId();
        response.companyId = report.getCompanyId();
        response.userId = report.getUserId();
        response.type = report.getType();
        response.format = report.getFormat();
        response.status = report.getStatus();
        response.fileName = report.getFileName();
        response.fileSize = report.getFileSize();
        response.createdAt = report.getCreatedAt();
        response.completedAt = report.getCompletedAt();
        response.errorMessage = report.getErrorMessage();
        return response;
    }
}