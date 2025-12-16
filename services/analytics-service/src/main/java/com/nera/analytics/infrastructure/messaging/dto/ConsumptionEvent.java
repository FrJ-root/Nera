package com.nera.analytics.infrastructure.messaging.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// Cette classe est une traduction DIRECTE du JSON fourni par Dev 2
public class ConsumptionEvent {
    public UUID eventId;
    public String eventType;
    public LocalDateTime timestamp;
    public Data data;

    public static class Data {
        public UUID recordId;
        public UUID deviceId;
        public UUID companyId;
        public double powerWatts;
        public double energyKwh;
        public double cpuPercent;
        public double memoryPercent;
        public String status;
        public List<Application> applications;
        public TopApp topApp;
    }

    public static class Application {
        public UUID appUsageId;
        public String name;
        public String category;
        public double cpuPercent;
        public double memoryMb;
        public double estimatedPowerWatts;
        public boolean isForeground;
        public long durationSeconds;
    }

    public static class TopApp {
        public String name;
        public double cpuPercent;
    }
}