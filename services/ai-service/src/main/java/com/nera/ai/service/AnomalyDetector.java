package com.nera.ai.service;

import com.nera.ai.dto.AnomalyRecord;
import com.nera.ai.dto.ConsumptionRecord;
import jakarta.enterprise.context.ApplicationScoped;
import org.jboss.logging.Logger;

@ApplicationScoped
public class AnomalyDetector {

    private static final Logger LOG = Logger.getLogger(AnomalyDetector.class);

    // This is where the AI Brain lives.
    // In Phase 2, we replace this logic with a call to the LLM.
    public AnomalyRecord analyze(ConsumptionRecord record) {

        // 1. Check for Power Spikes (Simple Heuristic for now)
        if (record.powerUsageWatts > 400.0) {
            LOG.warnf("⚠️ AI Detected Power Anomaly on device %s", record.deviceId);
            return new AnomalyRecord(
                    record.deviceId,
                    "power_usage",
                    record.powerUsageWatts,
                    150.0, // Expected average
                    0.95,  // Confidence
                    "Power usage significantly higher than historical average."
            );
        }

        // 2. Check for CPU Anomalies
        if (record.cpuUsagePercent > 90.0) {
            LOG.warnf("⚠️ AI Detected CPU Anomaly on device %s", record.deviceId);
            return new AnomalyRecord(
                    record.deviceId,
                    "cpu_usage",
                    record.cpuUsagePercent,
                    40.0,
                    0.88,
                    "CPU usage sustained high load."
            );
        }

        return null; // No anomaly detected
    }
}