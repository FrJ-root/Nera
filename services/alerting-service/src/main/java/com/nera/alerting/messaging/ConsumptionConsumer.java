package com.nera.alerting.messaging;

import java.util.List;
import java.util.UUID;
import jakarta.inject.Inject;
import io.quarkus.mailer.Mail;
import org.jboss.logging.Logger;
import com.nera.alerting.model.Alert;
import com.nera.alerting.dto.AlertEvent;
import com.nera.alerting.model.AlertRule;
import com.nera.alerting.dto.ConsumptionEvent;
import jakarta.transaction.Transactional;
import io.smallrye.common.annotation.Blocking;
import com.nera.alerting.model.enums.AlertStatus;
import io.quarkus.mailer.reactive.ReactiveMailer;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class ConsumptionConsumer {

    private static final Logger LOG = Logger.getLogger(ConsumptionConsumer.class);

    @Inject
    ObjectMapper objectMapper;

    @Inject
    ReactiveMailer reactiveMailer;

    @Inject
    @Channel("alerts-out")
    Emitter<String> alertEmitter;

    @Incoming("consumption-in")
    @Blocking
    @Transactional
    public void consume(String message) {
        try {
            ConsumptionEvent event = objectMapper.readValue(message, ConsumptionEvent.class);

            if (event.data != null) {
                checkRules(event.data);
            }

        } catch (Exception e) {
            LOG.error("Error processing metrics", e);
        }
    }

    private void checkRules(ConsumptionEvent.Data data) {
        List<AlertRule> rules = AlertRule.list("enabled", true);

        for (AlertRule rule : rules) {
            boolean triggered = false;
            double actualValue = 0.0;

            if ("power_usage".equals(rule.conditionMetric)) {
                triggered = rule.evaluate(data.powerWatts.floatValue());
                actualValue = data.powerWatts;
            } else if ("cpu_usage".equals(rule.conditionMetric)) {
                triggered = rule.evaluate(data.cpuPercent.floatValue());
                actualValue = data.cpuPercent;
            }

            if (triggered) {
                createAndDispatchAlert(rule, data, actualValue);
            }
        }
    }

    private void createAndDispatchAlert(AlertRule rule, ConsumptionEvent.Data data, double value) {
        LOG.infof("🚨 ALERT! Rule '%s' violated by Device %s (Value: %.2f)", rule.name, data.deviceId, value);

        Alert alert = new Alert();
        alert.deviceId = UUID.fromString(data.deviceId);
        alert.severity = rule.severity;
        alert.status = AlertStatus.ACTIVE;
        alert.title = "Rule Violation: " + rule.name;
        alert.message = String.format("Metric %s value %.2f exceeded limit %.2f",
                rule.conditionMetric, value, rule.conditionValue);
        alert.persist();

        AlertEvent event = new AlertEvent(alert.id, alert.deviceId, rule.severity.name(), alert.message, value);
        try {
            alertEmitter.send(objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            LOG.error("Failed to serialize alert event", e);
        }

        reactiveMailer.send(Mail.withText("admin@nera.com", "NERA Alert: " + rule.name, alert.message))
                .subscribe().with(
                        success -> LOG.info("📧 Email sent successfully"),
                        failure -> LOG.error("❌ Failed to send email", failure));
    }
}
