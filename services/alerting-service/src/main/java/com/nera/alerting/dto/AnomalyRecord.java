package com.nera.alerting.dto;

import java.time.Instant;
import java.util.UUID;

public class AnomalyRecord {
    public UUID deviceId;
    public Instant timestamp;
    public String metricName;
    public String description;
    public double actualValue;
    public double expectedValue;
    public double confidenceScore;

    @Override
    public String toString() {
        return "AnomalyRecord{deviceId=" + deviceId + ", metric=" + metricName + ", confidence=" + confidenceScore + "}";
    }
}