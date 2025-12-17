package com.nera.ai.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.ai.dto.AnomalyRecord;
import com.nera.ai.dto.ConsumptionRecord;
import com.nera.ai.service.AnomalyDetector;
import io.smallrye.common.annotation.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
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
    public void process(String message) {
        try {
            // 1. Deserialize
            ConsumptionRecord record = objectMapper.readValue(message, ConsumptionRecord.class);

            // 2. Analyze (Ask the AI)
            AnomalyRecord anomaly = anomalyDetector.analyze(record);

            // 3. If Anomaly -> Broadcast
            if (anomaly != null) {
                String json = objectMapper.writeValueAsString(anomaly);
                anomalyEmitter.send(json);
                LOG.infof("🚀 Published Anomaly Event for device %s", anomaly.deviceId);
            }

        } catch (Exception e) {
            LOG.error("Failed to process consumption record", e);
        }
    }
}