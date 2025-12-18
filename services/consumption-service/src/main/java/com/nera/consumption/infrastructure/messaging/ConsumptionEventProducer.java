package com.nera.consumption.infrastructure.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.consumption.api.dto.KafkaEventDTO;
import com.nera.consumption.domain.model.ApplicationUsage;
import com.nera.consumption.domain.model.ConsumptionRecord;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.jboss.logging.Logger;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * PRODUCER: ConsumptionEventProducer
 *
 * Envoie des événements Kafka au topic "consumption.events"
 */
@ApplicationScoped
public class ConsumptionEventProducer {

    private static final Logger LOG = Logger.getLogger(ConsumptionEventProducer.class);

    @Inject
    @Channel("consumption-events-out")
    Emitter<String> emitter;

    @Inject
    ObjectMapper objectMapper;

    public void sendConsumptionIngestedEvent(ConsumptionRecord record, UUID companyId) {
        try {
            List<KafkaEventDTO.ApplicationEventData> appEvents = record.applications.stream()
                    .map(this::toApplicationEventData)
                    .collect(Collectors.toList());

            KafkaEventDTO event = KafkaEventDTO.createConsumptionIngested(
                    record.id,
                    record.deviceId,
                    companyId,
                    record.timestamp,
                    record.powerWatts,
                    record.energyKwh,
                    record.cpuPercent,
                    record.memoryPercent,
                    record.status,
                    appEvents);

            String message = objectMapper.writeValueAsString(event);
            emitter.send(message);

            LOG.infof("✅ Kafka event sent: consumption.ingested | device=%s | apps=%d",
                    record.deviceId, record.applications.size());

        } catch (Exception e) {
            LOG.errorf(e, "❌ Failed to send Kafka event for record %s", record.id);
        }
    }

    private KafkaEventDTO.ApplicationEventData toApplicationEventData(ApplicationUsage app) {
        return KafkaEventDTO.ApplicationEventData.builder()
                .appUsageId(app.id != null ? app.id.toString() : null)
                .name(app.appName)
                .category(app.appCategory != null ? app.appCategory.name() : null)
                .cpuPercent(app.cpuPercent)
                .memoryMb(app.memoryMb)
                .estimatedPowerWatts(app.estimatedPowerWatts)
                .isForeground(app.isForeground)
                .durationSeconds(app.durationSeconds)
                .build();
    }
}