package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;

@ApplicationScoped
public class EcoScoreCalculator {

    private static final Logger LOG = Logger.getLogger(ConsumptionConsumer.class);

    @Inject
    EcoScoreCalculator calculator;

    @Incoming("consumption-in")
    @Blocking
    @Transactional
    public void process(ConsumptionEvent event) {
        if (!"consumption.ingested".equals(event.eventType)) {
            return; // On ignore les autres types d'événements
        }

        LOG.infof("⚡ Event reçu pour device %s", event.data.deviceId);

        // TODO: Appeler GET /api/v1/devices/{deviceId} (de Dev 2) pour avoir le expectedProfileWatts
        // Pour l'instant on MOCK la valeur "Profil développeur"
        double expectedWatts = 65.0;

        EcoScore score = calculator.calculate(event, expectedWatts);
        score.persist();

        LOG.infof("✅ EcoScore calculé: %d/100 (Grade %s)", score.score, score.grade);

        // TODO: Envoyer l'event "analytics.ecoscore.updated" vers le topic "analytics.events"
    }

    private int calculateEfficiency(double real, double expected) {
        if (expected == 0) return 0;
        double ratio = real / expected;
        if (ratio <= 1.0) return (int) (30 * (1 - (ratio * 0.2)));
        return (int) Math.max(0, 30 - ((ratio - 1.0) * 60));
    }

    private String assignGrade(int s) {
        if (s >= 90) return "A";
        if (s >= 80) return "B";
        if (s >= 65) return "C";
        if (s >= 50) return "D";
        return "F";
    }
}