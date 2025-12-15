package com.nera.analytics.infrastructure.messaging.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class AnalyticsEvent {
    public String eventType; // "ECO_SCORE_UPDATED"
    public UUID deviceId;
    public Object payload;   // L'objet EcoScore complet
    public LocalDateTime timestamp;

    public AnalyticsEvent(String eventType, UUID deviceId, Object payload) {
        this.eventType = eventType;
        this.deviceId = deviceId;
        this.payload = payload;
        this.timestamp = LocalDateTime.now();
    }
}