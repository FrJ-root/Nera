package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;

@ApplicationScoped
public class EcoScoreCalculator {

    private static final double PEAK_THRESHOLD_WATTS = 150.0;
    private static final int WORK_START_HOUR = 8;
    private static final int WORK_END_HOUR = 19;

    public EcoScore calculate(ConsumptionEvent event, double expectedProfileWatts) {
        EcoScore score = new EcoScore();
        ConsumptionEvent.Data data = event.data;

        score.deviceId = data.deviceId;
        score.calculatedAt = LocalDateTime.now();
        score.status = data.status;

        score.efficiencyScore = calculateEfficiency(data.powerWatts, expectedProfileWatts);
        score.idleScore = ("IDLE".equalsIgnoreCase(data.status)) ? 10 : 25;
        int peakCount = (data.powerWatts > PEAK_THRESHOLD_WATTS) ? 1 : 0;
        score.peakScore = 20 - (peakCount * 5);
        int currentHour = event.timestamp.getHour();
        boolean isOffHours = currentHour < WORK_START_HOUR || currentHour > WORK_END_HOUR;
        score.offHoursScore = isOffHours ? 5 : 25;

        score.score = score.efficiencyScore + score.idleScore + score.peakScore + score.offHoursScore;
        score.grade = assignGrade(score.score);

        return score;
    }

    private int calculateEfficiency(double real, double expected) {
        if (expected == 0) return 0;
        double ratio = real / expected;
        if (ratio <= 1.0) {
            return (int) (30 * (1 - (ratio * 0.2)));
        } else {
            return (int) Math.max(0, 30 - ((ratio - 1.0) * 60));
        }
    }

    private String assignGrade(int s) {
        if (s >= 90) return "A";
        if (s >= 80) return "B";
        if (s >= 65) return "C";
        if (s >= 50) return "D";
        return "F";
    }
}