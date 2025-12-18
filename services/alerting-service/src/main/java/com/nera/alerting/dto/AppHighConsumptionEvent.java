package com.nera.alerting.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class AppHighConsumptionEvent {
    public UUID eventId;
    public String eventType;
    public LocalDateTime timestamp;
    public Data data;

    public static class Data {
        public UUID companyId;
        public String appName;
        public String category;
        public double currentEnergyKwh;
        public double expectedEnergyKwh;
        public double deviationPercent;
        public int affectedDevices;
        public String period;
    }
}
