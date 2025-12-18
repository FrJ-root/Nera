package com.nera.alerting.messaging;

import java.util.List;
import jakarta.inject.Inject;
import io.quarkus.mailer.Mail;
import org.jboss.logging.Logger;
import com.nera.alerting.model.Alert;
import com.nera.alerting.dto.AlertEvent;
import com.nera.alerting.model.AlertRule;
import jakarta.transaction.Transactional;
import io.smallrye.common.annotation.Blocking;
import com.nera.alerting.dto.ConsumptionRecord;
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
            ConsumptionRecord record = objectMapper.readValue(message, ConsumptionRecord.class);

            checkRules(record);

        } catch (Exception e) {
            LOG.error("Error processing metrics", e);
        }
    }

    private void checkRules(ConsumptionRecord record) {
        List<AlertRule> rules = AlertRule.list("enabled", true);

        for (AlertRule rule : rules) {
            boolean triggered = false;
            double actualValue = 0.0;

            if ("power_usage".equals(rule.conditionMetric)) {
                triggered = rule.evaluate((float) record.powerUsageWatts);
                actualValue = record.powerUsageWatts;
            } else if ("cpu_usage".equals(rule.conditionMetric)) {
                triggered = rule.evaluate((float) record.cpuUsagePercent);
                actualValue = record.cpuUsagePercent;
            }

            if (triggered) {
                createAndDispatchAlert(rule, record, actualValue);
            }
        }
    }

    private void createAndDispatchAlert(AlertRule rule, ConsumptionRecord record, double value) {
        LOG.infof("🚨 ALERT! Rule '%s' violated by Device %s (Value: %.2f)", rule.name, record.deviceId, value);

        Alert alert = new Alert();
        alert.deviceId = record.deviceId;
        alert.severity = rule.severity;
        alert.status = AlertStatus.ACTIVE;
        alert.title = "Rule Violation: " + rule.name;
        alert.message = String.format("Metric %s value %.2f exceeded limit %.2f",
                rule.conditionMetric, value, rule.conditionValue);
        alert.persist();

        AlertEvent event = new AlertEvent(alert.id, record.deviceId, rule.severity.name(), alert.message, value);
        try {
            alertEmitter.send(objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            LOG.error("Failed to serialize alert event", e);
        }

        reactiveMailer.send(Mail.withText("admin@nera.com", "NERA Alert: " + rule.name, alert.message))
                .subscribe().with(
                        success -> LOG.info("📧 Email sent successfully"),
                        failure -> LOG.error("❌ Failed to send email", failure)
                );
    }
}