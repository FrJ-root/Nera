package com.nera.ai.dto;

import java.time.Instant;

public class AnomalyRecord {
    public String deviceId;
    public Instant timestamp;
    public String metricName;
    public double actualValue;
    public double expectedValue;
    public double confidenceScore;
    public String description;

    public AnomalyRecord() {}

    public AnomalyRecord(String deviceId, String metricName, double actualValue, double expectedValue, double confidenceScore, String description) {
        this.deviceId = deviceId;
        this.metricName = metricName;
        this.actualValue = actualValue;
        this.expectedValue = expectedValue;
        this.confidenceScore = confidenceScore;
        this.description = description;
        this.timestamp = Instant.now();
    }
}