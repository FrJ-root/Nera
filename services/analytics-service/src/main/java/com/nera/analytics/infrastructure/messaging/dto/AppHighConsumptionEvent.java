package com.nera.analytics.infrastructure.messaging.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Event Kafka publié quand une application consomme anormalement (Z-score MAD >
 * seuil critique)
 * Topic: analytics.events
 * EventType: analytics.app.high_consumption
 */
public class AppHighConsumptionEvent {

    public UUID eventId;
    public final String eventType = "analytics.app.high_consumption";
    public LocalDateTime timestamp;
    public Data data;

    public AppHighConsumptionEvent() {
        this.eventId = UUID.randomUUID();
        this.timestamp = LocalDateTime.now();
    }

    public static AppHighConsumptionEvent create(UUID companyId, String appName, String category,
            double currentEnergyKwh, double expectedEnergyKwh,
            double deviationPercent, int affectedDevices, String period) {
        AppHighConsumptionEvent event = new AppHighConsumptionEvent();
        event.data = new Data();
        event.data.companyId = companyId;
        event.data.appName = appName;
        event.data.category = category;
        event.data.currentEnergyKwh = currentEnergyKwh;
        event.data.expectedEnergyKwh = expectedEnergyKwh;
        event.data.deviationPercent = deviationPercent;
        event.data.affectedDevices = affectedDevices;
        event.data.period = period;
        return event;
    }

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
