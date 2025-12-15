package com.nera.analytics.infrastructure.messaging;

import com.nera.analytics.domain.model.EcoScore;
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
    @RestClient // Injection du client pour appeler Dev 2
    ConsumptionServiceClient consumptionClient;

    @Inject
    @Channel("analytics-out") // Canal de sortie défini dans application.properties
    Emitter<EcoScoreUpdatedEvent> eventEmitter;

    @Incoming("consumption-in")
    @Blocking
    @Transactional
    public void process(ConsumptionEvent event) {
        if (!"consumption.ingested".equals(event.eventType)) {
            return; // On ignore les autres types d'événements
        }

        LOG.infof("⚡ Event reçu pour device %s", event.data.deviceId);

        try {
            // 1. RÉCUPÉRER LE PROFIL (Appel API vers Dev 2)
            DeviceProfileDto deviceProfile = consumptionClient.getDeviceProfile(event.data.deviceId);
            double expectedWatts = deviceProfile.profile.expectedPowerWatts;
            LOG.infof("Profil récupéré pour %s. Consommation attendue: %.2f W", deviceProfile.name, expectedWatts);

            // 2. RÉCUPÉRER LE SCORE PRÉCÉDENT
            Optional<EcoScore> previousScoreOpt = EcoScore.find("deviceId = ?1 order by calculatedAt desc", event.data.deviceId).firstResultOptional();
            Integer previousScoreValue = previousScoreOpt.map(s -> s.score).orElse(null);

            // 3. CALCULER LE NOUVEAU SCORE
            EcoScore newScore = calculator.calculate(event, expectedWatts);
            newScore.persist();
            LOG.infof("✅ EcoScore calculé: %d/100 (Grade %s)", newScore.score, newScore.grade);

            // 4. PUBLIER LE NOUVEAU SCORE SUR KAFKA
            EcoScoreUpdatedEvent outgoingEvent = new EcoScoreUpdatedEvent(newScore, previousScoreValue);
            eventEmitter.send(outgoingEvent);
            LOG.infof("🚀 Event 'analytics.ecoscore.updated' publié sur Kafka.");

        } catch (Exception e) {
            LOG.errorf(e, "❌ Erreur critique lors du traitement du device %s", event.data.deviceId);
            // Ici, on pourrait envoyer le message dans une "Dead Letter Queue" (DLQ)
        }
    }
}