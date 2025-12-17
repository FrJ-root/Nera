package com.nera.reporting.api.dto;

import com.nera.reporting.domain.model.ReportFormat;
import com.nera.reporting.domain.model.ReportType;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * DTO pour la création d'un rapport
 */
public class CreateReportRequest {

    @NotNull(message = "Company ID is required")
    public UUID companyId;

    @NotNull(message = "User ID is required")
    public UUID userId;

    @NotNull(message = "Report type is required")
    public ReportType type;

    @NotNull(message = "Report format is required")
    public ReportFormat format;

    // Constructeur par défaut
    public CreateReportRequest() {
    }

    // Constructeur avec paramètres
    public CreateReportRequest(UUID companyId, UUID userId, ReportType type, ReportFormat format) {
        this.companyId = companyId;
        this.userId = userId;
        this.type = type;
        this.format = format;
    }
}