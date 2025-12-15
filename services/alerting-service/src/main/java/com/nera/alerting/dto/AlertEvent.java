package com.nera.alerting.dto;

import java.time.Instant;
import java.util.UUID;

public class AlertEvent {
    public UUID alertId;
    public UUID deviceId;
    public String severity;
    public String message;
    public Instant timestamp;
    public double value;

    public AlertEvent(UUID alertId, UUID deviceId, String severity, String message, double value) {
        this.alertId = alertId;
        this.deviceId = deviceId;
        this.severity = severity;
        this.message = message;
        this.value = value;
        this.timestamp = Instant.now();
    }
}