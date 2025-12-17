package com.nera.consumption.infrastructure.messaging;

import com.fasterxml.jackson. databind.ObjectMapper;
import com. nera.consumption.api.dto.KafkaEventDTO;
import com.nera.consumption.domain. model.ApplicationUsage;
import com.nera. consumption.domain.model.ConsumptionRecord;
import jakarta.enterprise.context. ApplicationScoped;
import jakarta.inject. Inject;
import org.eclipse.microprofile. reactive.messaging.Channel;
import org. eclipse.microprofile.reactive.messaging. Emitter;
import org.jboss.logging. Logger;
import java.util.List;
import java.util. UUID;
import java.util. stream.Collectors;

/**
 * PRODUCER: ConsumptionEventProducer
 *
 * Envoie des événements Kafka au topic "consumption.events"
 * Ces événements sont consommés par DEV 3 (Analytics Service)
 *
 * Flux:
 * 1. Agent envoie données → POST /ingest
 * 2. Données stockées en base
 * 3. CE PRODUCER envoie événement Kafka → consumption.events
 * 4. DEV 3 reçoit l'événement et calcule EcoScore, etc.
 */
@ApplicationScoped
public class ConsumptionEventProducer {

    private static final Logger LOG = Logger.getLogger(ConsumptionEventProducer. class);

    /**
     * Emitter Kafka - envoie les messages au topic configuré dans application.properties
     * mp.messaging.outgoing.consumption-events-out.topic=consumption. events
     */
    @Inject
    @Channel("consumption-events-out")
    Emitter<String> emitter;

    /**
     * ObjectMapper pour convertir les objets en JSON
     */
    @Inject
    ObjectMapper objectMapper;

    /**
     * Envoie un événement "consumption.ingested" après une ingestion réussie
     *
     * @param record L'enregistrement de consommation créé
     * @param companyId ID de l'entreprise
     */
    public void sendConsumptionIngestedEvent(ConsumptionRecord record, UUID companyId) {
        try {
            // Convertir les applications en format Kafka
            List<KafkaEventDTO. ApplicationEventData> appEvents = record.applications. stream()
                    .map(this::toApplicationEventData)
                    .collect(Collectors.toList());

            // Créer l'événement Kafka avec le Builder
            KafkaEventDTO event = KafkaEventDTO.createConsumptionIngested(
                    record.id,
                    record.deviceId,
                    companyId,
                    record.timestamp,
                    record. powerWatts,
                    record. energyKwh,
                    record.cpuPercent,
                    record.memoryPercent,
                    record.status,
                    appEvents
            );

            // Sérialiser en JSON
            String message = objectMapper.writeValueAsString(event);

            // Envoyer au topic Kafka
            emitter.send(message);

            LOG.infof("✅ Kafka event sent: consumption.ingested | device=%s | apps=%d",
                    record. deviceId, record.applications.size());

        } catch (Exception e) {
            LOG.errorf(e, "❌ Failed to send Kafka event for record %s", record. id);
            // On ne lance pas d'exception pour ne pas bloquer l'ingestion
            // L'événement sera perdu mais les données sont en base
        }
    }

    /**
     * Convertit une ApplicationUsage en ApplicationEventData pour Kafka
     */
    private KafkaEventDTO. ApplicationEventData toApplicationEventData(ApplicationUsage app) {
        return KafkaEventDTO.ApplicationEventData. builder()
                .appUsageId(app.id != null ? app.id. toString() : null)
                .name(app.appName)
                .category(app.appCategory != null ? app.appCategory.name() : null)
                .cpuPercent(app.cpuPercent)
                .memoryMb(app.memoryMb)
                .estimatedPowerWatts(app.estimatedPowerWatts)
                .isForeground(app. isForeground)
                .durationSeconds(app. durationSeconds)
                .build();
    }
}