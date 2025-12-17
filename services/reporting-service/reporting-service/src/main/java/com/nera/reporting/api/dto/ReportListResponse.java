// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/api/dto/ReportListResponse.java
// ═══════════════════════════════════════════════════════════════

package com.nera.reporting.api.dto;

import java.util.List;

/**
 * DTO pour la réponse contenant une liste de rapports
 */
public class ReportListResponse {

    public int total;
    public List<ReportResponse> reports;

    public ReportListResponse() {
    }

    public ReportListResponse(List<ReportResponse> reports) {
        this.reports = reports;
        this.total = reports != null ? reports.size() : 0;
    }
}