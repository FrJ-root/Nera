package com.nera.ai.dto;

import java.time.Instant;
import java.util.UUID;

public class ConsumptionRecord {
    public UUID deviceId;
    public Instant timestamp;
    public double powerUsageWatts;
    public double cpuUsagePercent;
    public double memoryUsagePercent;
}