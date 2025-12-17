package com.nera.ai.dto;

import java.time.Instant;

public class ConsumptionRecord {
    public String deviceId; // CHANGED from UUID to String
    public Instant timestamp;
    public double powerUsageWatts;
    public double cpuUsagePercent;
    public double memoryUsagePercent;
}