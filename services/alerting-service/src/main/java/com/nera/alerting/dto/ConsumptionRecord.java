package com.nera.alerting.dto;

import java.time.Instant;
import java.util.UUID;

// This is the Data Transfer Object
public class ConsumptionRecord {
    public UUID deviceId;
    public Instant timestamp;
    public double powerUsageWatts;
    public double cpuUsagePercent;
    public double memoryUsagePercent;

    public ConsumptionRecord() {}

    @Override
    public String toString() {
        return "ConsumptionRecord{deviceId=" + deviceId + ", power=" + powerUsageWatts + "W}";
    }
}