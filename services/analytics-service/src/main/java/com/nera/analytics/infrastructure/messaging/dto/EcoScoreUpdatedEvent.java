package com.nera.analytics.infrastructure.messaging.dto;

import com.nera.analytics.domain.model.EcoScore;
import java.time.LocalDateTime;
import java.util.UUID;

// Représente le JSON de l'événement "analytics.ecoscore.updated"
public class EcoScoreUpdatedEvent {
    public final String eventType = "analytics.ecoscore.updated";
    public final LocalDateTime timestamp = LocalDateTime.now();
    public Data data;

    public EcoScoreUpdatedEvent(EcoScore score, Integer previousScore) {
        this.data = new Data(score.deviceId, score.score, previousScore);
    }

    public static class Data {
        public UUID deviceId;
        public int score;
        public Integer previousScore; // Peut être null si c'est le premier score

        public Data(UUID deviceId, int score, Integer previousScore) {
            this.deviceId = deviceId;
            this.score = score;
            this.previousScore = previousScore;
        }
    }
}