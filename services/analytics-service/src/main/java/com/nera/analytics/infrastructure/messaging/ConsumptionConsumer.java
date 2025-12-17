package com.nera.analytics.infrastructure.messaging;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.service.ApplicationAnalyticsService;
import com.nera.analytics.domain.service.EcoScoreCalculator;
import com.nera.analytics.infrastructure.client.ConsumptionServiceClient;
import com.nera.analytics.infrastructure.client.dto.DeviceProfileDto;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import com.nera.analytics.infrastructure.messaging.dto.EcoScoreUpdatedEvent;
import io.smallrye.reactive.messaging.annotations.Blocking;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;
import java.util.Optional;

@ApplicationScoped
public class ConsumptionConsumer {

    private static final Logger LOG = Logger.getLogger(ConsumptionConsumer.class);

    @Inject
    EcoScoreCalculator calculator;

    @Inject
    @RestClient
    ConsumptionServiceClient consumptionClient;

    @Inject
    @Channel("analytics-out")
    Emitter<EcoScoreUpdatedEvent> eventEmitter;

    @Inject
    ApplicationAnalyticsService appAnalyticsService;

    @Incoming("consumption-in")
    @Blocking
    @Transactional
    public void process(ConsumptionEvent event) {
        if (!"consumption.ingested".equals(event.eventType)) {
            return;
        }

        LOG.infof("⚡ Event reçu pour device %s", event.data.deviceId);

        // --- TRAITEMENT DE L'ECO-SCORE ---
        try {
            DeviceProfileDto deviceProfile = consumptionClient.getDeviceProfile(event.data.deviceId);
            double expectedWatts = deviceProfile.profile.expectedPowerWatts;
            Optional<EcoScore> previousScoreOpt = EcoScore.find("deviceId = ?1 order by calculatedAt desc", event.data.deviceId).firstResultOptional();
            Integer previousScoreValue = previousScoreOpt.map(s -> s.score).orElse(null);

            EcoScore newScore = calculator.calculate(event, expectedWatts);
            newScore.persist();
            LOG.infof("✅ EcoScore calculé: %d/100 (Grade %s)", newScore.score, newScore.grade);

            EcoScoreUpdatedEvent outgoingEvent = new EcoScoreUpdatedEvent(newScore, previousScoreValue);
            eventEmitter.send(outgoingEvent);
            LOG.infof("🚀 Event 'analytics.ecoscore.updated' publié sur Kafka.");
        } catch (Exception e) {
            LOG.errorf(e, "❌ Erreur lors du traitement de l'Eco-Score pour le device %s. L'analyse des applications continue.", event.data.deviceId);
        }

        // --- TRAITEMENT DES APPLICATIONS ---
        try {
            appAnalyticsService.processApplicationUsage(event);
            LOG.infof("📈 Données pour %d application(s) traitées.",
                    event.data.applications != null ? event.data.applications.size() : 0);
        } catch (Exception e) {
            LOG.errorf(e, "❌ Erreur lors du traitement des applications pour le device %s.", event.data.deviceId);
        }
    }
}