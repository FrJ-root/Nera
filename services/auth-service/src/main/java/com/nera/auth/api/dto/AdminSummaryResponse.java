package com.nera.auth.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminSummaryResponse {
    private long companiesCount;
    private long managersCount;
    private List<Activity> recentActivities;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Activity {
        private String companyName;
        private String managerName;
        private String status;
        private String date;
    }
}
