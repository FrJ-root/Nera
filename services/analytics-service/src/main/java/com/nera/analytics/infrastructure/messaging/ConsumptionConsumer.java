package com.nera.analytics.infrastructure.messaging;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.service.EcoScoreCalculator;
import com.nera.analytics.infrastructure.messaging.dto.AnalyticsEvent;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import io.smallrye.reactive.messaging.annotations.Blocking;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ConsumptionConsumer {

    private static final Logger LOG = Logger.getLogger(ConsumptionConsumer.class);

    @Inject
    EcoScoreCalculator calculator;

    @Inject
    @Channel("analytics-out")
    Emitter<AnalyticsEvent> eventEmitter;

    @Incoming("consumption-in")
    @Blocking
    @Transactional
    public void process(ConsumptionEvent event) {
        try {
            LOG.infof("⚡ Event reçu pour device %s (Avg: %.2f W)", event.deviceId, event.summary.avgPowerWatts);

            // TODO: Appeler l'API Consumption Service (Dev 2) pour avoir le vrai profil
            // Pour l'instant, on MOCK le profil "Développeur" (65 Watts attendus)
            double expectedWatts = 65.0;

            // Calcul
            EcoScore score = calculator.calculate(event, expectedWatts);

            // Persistance
            score.persist();
            LOG.infof("✅ Score calculé: %d/100 (Grade %s)", score.score, score.grade);

            // Publication
            AnalyticsEvent outgoing = new AnalyticsEvent("ECO_SCORE_UPDATED", event.deviceId, score);
            eventEmitter.send(outgoing);

        } catch (Exception e) {
            LOG.error("❌ Erreur lors du calcul du score", e);
        }
    }
}