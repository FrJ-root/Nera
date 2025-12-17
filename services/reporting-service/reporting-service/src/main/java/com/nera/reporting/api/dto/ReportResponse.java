package com.nera.reporting.api.dto;

import com.nera.reporting.domain.model.Report;
import com.nera.reporting.domain.model.ReportFormat;
import com.nera.reporting.domain.model.ReportStatus;
import com.nera.reporting.domain.model.ReportType;

import java.time.LocalDateTime;
import java.util.UUID;

public class ReportResponse {

    public UUID id;
    public UUID companyId;
    public UUID userId;
    public ReportType type;
    public ReportFormat format;
    public ReportStatus status;
    public String fileName;
    public Long fileSize;
    public LocalDateTime createdAt;
    public LocalDateTime completedAt;
    public String errorMessage;

    // Constructeur par défaut
    public ReportResponse() {
    }

    // Factory method pour créer depuis une entité
    public static ReportResponse fromEntity(Report report) {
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