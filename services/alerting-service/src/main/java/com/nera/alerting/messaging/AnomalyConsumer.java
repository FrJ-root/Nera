package com.nera.alerting.messaging;

import jakarta.inject.Inject;
import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import org.jboss.logging.Logger;
import com.nera.alerting.model.Alert;
import com.nera.alerting.dto.AlertEvent;
import jakarta.transaction.Transactional;
import com.nera.alerting.dto.AppHighConsumptionEvent;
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
            AppHighConsumptionEvent anomaly = objectMapper.readValue(message, AppHighConsumptionEvent.class);
            LOG.warnf("🔮 ANOMALY RECEIVED for Company %s: %s", anomaly.data.companyId, anomaly.data.appName);

            // Logic: High consumption anomalies are always critical
            createAnomalyAlert(anomaly.data);

        } catch (Exception e) {
            LOG.error("Failed to process anomaly", e);
        }
    }

    private void createAnomalyAlert(AppHighConsumptionEvent.Data data) {
        // 1. Save Alert
        Alert alert = new Alert();
        alert.severity = AlertSeverity.CRITICAL;
        alert.status = AlertStatus.ACTIVE;
        alert.title = "AI High Consumption: " + data.appName;
        alert.message = String.format(
                "AI detected unusual high consumption for application '%s'. Current: %.4f kWh (Expected: %.4f kWh). Deviation: %.1f%%.",
                data.appName, data.currentEnergyKwh, data.expectedEnergyKwh, data.deviationPercent);

        alert.persist();

        // 2. Publish Event
        AlertEvent event = new AlertEvent(alert.id, data.companyId, "CRITICAL", alert.message, data.currentEnergyKwh);
        try {
            alertEmitter.send(objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            LOG.error("Failed to serialize alert event", e);
        }

        // 3. Notify
        mailer.send(Mail.withText("admin@nera.com", "NERA AI Alert: " + alert.title, alert.message));
    }
}
