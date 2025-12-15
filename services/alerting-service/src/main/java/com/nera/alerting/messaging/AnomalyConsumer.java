package com.nera.alerting.messaging;

import jakarta.inject.Inject;
import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import org.jboss.logging.Logger;
import com.nera.alerting.model.Alert;
import com.nera.alerting.dto.AlertEvent;
import jakarta.transaction.Transactional;
import com.nera.alerting.dto.AnomalyRecord;
import io.smallrye.common.annotation.Blocking;
import com.nera.alerting.model.enums.AlertStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.alerting.model.enums.AlertSeverity;
import jakarta.enterprise.context.ApplicationScoped;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class AnomalyConsumer {

    private static final Logger LOG = Logger.getLogger(AnomalyConsumer.class);

    @Inject
    ObjectMapper objectMapper;

    @Inject
    Mailer mailer;

    @Inject
    @Channel("alerts-out")
    Emitter<String> alertEmitter;

    @Incoming("anomalies-in")
    @Blocking
    @Transactional
    public void consume(String message) {
        try {
            AnomalyRecord anomaly = objectMapper.readValue(message, AnomalyRecord.class);
            LOG.warnf("🔮 ANOMALY RECEIVED for Device %s: %s", anomaly.deviceId, anomaly.description);

            // Logic: If confidence is high (> 80%), treat as immediate alert
            if (anomaly.confidenceScore > 0.8) {
                createAnomalyAlert(anomaly);
            }

        } catch (Exception e) {
            LOG.error("Failed to process anomaly", e);
        }
    }

    private void createAnomalyAlert(AnomalyRecord anomaly) {
        // 1. Save Alert
        Alert alert = new Alert();
        alert.deviceId = anomaly.deviceId;
        alert.severity = AlertSeverity.CRITICAL;
        alert.status = AlertStatus.ACTIVE;
        alert.title = "AI Anomaly Detected: " + anomaly.metricName;
        alert.message = String.format("AI detected unusual behavior. Value: %.2f (Expected: %.2f). Confidence: %.0f%%. %s",
                anomaly.actualValue, anomaly.expectedValue, anomaly.confidenceScore * 100, anomaly.description);

        alert.persist();

        // 2. Publish Event
        AlertEvent event = new AlertEvent(alert.id, anomaly.deviceId, "CRITICAL", alert.message, anomaly.actualValue);
        try {
            alertEmitter.send(objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            LOG.error("Failed to serialize alert event", e);
        }

        // 3. Notify
        mailer.send(Mail.withText("admin@nera.com", "NERA AI Alert: " + alert.title, alert.message));
    }
}