package com.nera.alerting.dto;

import java.time.Instant;
import java.util.UUID;

public class AlertEvent {
    public UUID alertId;
    public double value;
    public UUID deviceId;
    public String message;
    public String severity;
    public Instant timestamp;

    public AlertEvent(UUID alertId, UUID deviceId, String severity, String message, double value) {
        this.alertId = alertId;
        this.deviceId = deviceId;
        this.severity = severity;
        this.message = message;
        this.value = value;
        this.timestamp = Instant.now();
    }
}