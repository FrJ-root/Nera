package com.nera.analytics.infrastructure.messaging.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ConsumptionEvent {
    public UUID deviceId;
    public Period period;
    public Summary summary;
    public List<Record> records; // Pour analyser les pics et heures creuses

    public static class Period {
        public LocalDateTime start;
        public LocalDateTime end;
    }

    public static class Summary {
        public double totalEnergyKwh;
        public double avgPowerWatts;
        public double maxPowerWatts;
        public long activeMinutes;
    }

    public static class Record {
        public LocalDateTime timestamp;
        public double powerWatts;
    }
}