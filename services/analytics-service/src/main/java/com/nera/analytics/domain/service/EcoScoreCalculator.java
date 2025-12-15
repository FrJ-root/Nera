package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;

@ApplicationScoped
public class EcoScoreCalculator {

    // Seuil arbitraire pour considérer un "Pic" (ex: > 150 Watts)
    private static final double PEAK_THRESHOLD = 150.0;

    // Heures de bureau (ex: 8h - 19h)
    private static final int WORK_START_HOUR = 8;
    private static final int WORK_END_HOUR = 19;

    public EcoScore calculate(ConsumptionEvent event, double expectedProfileWatts) {
        EcoScore score = new EcoScore();
        score.deviceId = event.deviceId;
        score.calculatedAt = LocalDateTime.now();
        score.status = "ACTIVE"; // Valeur par défaut

        // 1. EFFICACITÉ (30 pts)
        double realWatts = event.summary.avgPowerWatts;
        score.efficiencyScore = calculateEfficiency(realWatts, expectedProfileWatts);

        // 2. INACTIVITÉ (25 pts)
        // Simplification : On estime l'idle basé sur la puissance très basse (< 10W)
        long idleRecords = event.records.stream().filter(r -> r.powerWatts < 10).count();
        double idlePercentage = (double) idleRecords / event.records.size();
        score.idleScore = calculateIdle(idlePercentage);

        // 3. PICS (20 pts)
        long peakCount = event.records.stream().filter(r -> r.powerWatts > PEAK_THRESHOLD).count();
        score.peakScore = calculatePeaks((int) peakCount);

        // 4. HORAIRES (25 pts)
        long offHoursCount = event.records.stream()
                .filter(r -> r.timestamp.getHour() < WORK_START_HOUR || r.timestamp.getHour() > WORK_END_HOUR)
                .count();
        // On convertit le nombre de records en heures (supposons 1 record = 15 min = 0.25h)
        // C'est une estimation pour l'exercice
        double offHoursDuration = offHoursCount * 0.25;
        score.offHoursScore = calculateOffHours(offHoursDuration);

        // TOTAL & GRADE
        score.score = score.efficiencyScore + score.idleScore + score.peakScore + score.offHoursScore;
        score.grade = assignGrade(score.score);

        return score;
    }

    private int calculateEfficiency(double real, double expected) {
        if (expected == 0) return 0;
        double ratio = real / expected;
        if (ratio <= 1.0) return (int) (30 * (1 - (ratio * 0.2)));
        return (int) Math.max(0, 30 - ((ratio - 1.0) * 60));
    }

    private int calculateIdle(double percentage) {
        return (int) Math.max(0, 25 * (1 - (percentage * 2)));
    }

    private int calculatePeaks(int count) {
        return Math.max(0, 20 - (count * 2)); // -2 pts par pic
    }

    private int calculateOffHours(double hours) {
        return (int) Math.max(0, 25 - (hours * 2)); // -2 pts par heure hors délai
    }

    private String assignGrade(int s) {
        if (s >= 90) return "A";
        if (s >= 80) return "B";
        if (s >= 65) return "C";
        if (s >= 50) return "D";
        return "F";
    }
}