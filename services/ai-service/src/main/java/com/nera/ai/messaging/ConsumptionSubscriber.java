package com.nera.ai.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.ai.dto.AnomalyRecord;
import com.nera.ai.dto.ConsumptionRecord;
import com.nera.ai.service.AnomalyDetector;
import io.smallrye.common.annotation.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.control.ActivateRequestContext; // IMPORT THIS
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ConsumptionSubscriber {

    private static final Logger LOG = Logger.getLogger(ConsumptionSubscriber.class);

    @Inject
    ObjectMapper objectMapper;

    @Inject
    AnomalyDetector anomalyDetector;

    @Inject
    @Channel("anomalies-out")
    Emitter<String> anomalyEmitter;

    @Incoming("consumption-in")
    @Blocking
    @ActivateRequestContext // FIX: Keeps the AI bean alive
    public void process(String message) {
        try {
            ConsumptionRecord record = objectMapper.readValue(message, ConsumptionRecord.class);

            // Ask the AI
            AnomalyRecord anomaly = anomalyDetector.analyze(record);

            if (anomaly != null) {
                String json = objectMapper.writeValueAsString(anomaly);
                anomalyEmitter.send(json);
                LOG.infof("🚀 Published Anomaly Event for device %s", record.deviceId);
            }

        } catch (Exception e) {
            LOG.error("Failed to process consumption record", e);
        }
    }
}