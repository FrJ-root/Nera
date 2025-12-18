package com.nera.alerting.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ConsumptionEvent {
    public String eventId;
    public String eventType;
    public LocalDateTime timestamp;
    public Data data;

    public static class Data {
        public String recordId;
        public String deviceId;
        public String companyId;
        public LocalDateTime timestamp;
        public Double powerWatts;
        public Double energyKwh;
        public Double cpuPercent;
        public Double memoryPercent;
        public String status;
        public List<Application> applications;
        public TopApp topApp;
    }

    public static class Application {
        public String appUsageId;
        public String name;
        public String category;
        public Double cpuPercent;
        public Long memoryMb;
        public Double estimatedPowerWatts;
        public Boolean isForeground;
        public Integer durationSeconds;
    }

    public static class TopApp {
        public String name;
        public Double cpuPercent;
    }
}
