package com.nera.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.ai.dto.AnomalyRecord;
import com.nera.ai.dto.ConsumptionRecord;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped
public class AnomalyDetector {

    private static final Logger LOG = Logger.getLogger(AnomalyDetector.class);

    @Inject
    AiAssistant aiAssistant;

    @Inject
    ObjectMapper objectMapper;

    public AnomalyRecord analyze(ConsumptionRecord record) {
        try {
            // 1. Convert Record to String for the AI
            String recordJson = objectMapper.writeValueAsString(record);

            // 2. Ask the AI
            LOG.info("🤖 Asking AI to analyze device: " + record.deviceId);

            // This is the method that was failing
            String response = aiAssistant.analyze(recordJson);

            // 3. Parse AI Response
            JsonNode jsonResponse = objectMapper.readTree(response);
            boolean isAnomaly = jsonResponse.get("isAnomaly").asBoolean();

            if (isAnomaly) {
                String reason = jsonResponse.get("reason").asText();
                double confidence = jsonResponse.get("confidence").asDouble();

                LOG.warnf("⚠️ AI Detected Anomaly! %s (Confidence: %.2f)", reason, confidence);

                return new AnomalyRecord(
                        record.deviceId,
                        "ai_detected",
                        0.0,
                        0.0,
                        confidence,
                        reason
                );
            }

        } catch (Exception e) {
            LOG.error("Failed to analyze with AI", e);
        }

        return null; // No anomaly detected
    }
}