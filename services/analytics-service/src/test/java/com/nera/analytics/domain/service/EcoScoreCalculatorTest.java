package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour EcoScoreCalculator
 */
class EcoScoreCalculatorTest {

    private EcoScoreCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new EcoScoreCalculator();
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS EFFICIENCY SCORE
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculate - consommation inférieure au profil donne bon score efficacité")
    void calculate_belowExpectedPower_highEfficiencyScore() {
        ConsumptionEvent event = createEvent(45.0, "ACTIVE", 10); // 45W, heure travail
        double expectedPower = 65.0; // Profil développeur

        EcoScore score = calculator.calculate(event, expectedPower);

        // ratio = 45/65 = 0.69, efficacité devrait être bonne
        assertTrue(score.efficiencyScore >= 24,
                "Efficacité devrait être >= 24 pour consommation sous le profil");
    }

    @Test
    @DisplayName("calculate - consommation supérieure au profil donne score efficacité réduit")
    void calculate_aboveExpectedPower_lowerEfficiencyScore() {
        ConsumptionEvent event = createEvent(100.0, "ACTIVE", 10); // 100W
        double expectedPower = 65.0;

        EcoScore score = calculator.calculate(event, expectedPower);

        // ratio = 100/65 = 1.54, efficacité devrait être réduite
        assertTrue(score.efficiencyScore < 30,
                "Efficacité devrait être < 30 pour consommation au-dessus du profil");
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS IDLE SCORE
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculate - status IDLE donne score idle faible")
    void calculate_idleStatus_lowIdleScore() {
        ConsumptionEvent event = createEvent(30.0, "IDLE", 10);

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(10, score.idleScore, "IDLE devrait donner score = 10");
    }

    @Test
    @DisplayName("calculate - status ACTIVE donne score idle maximum")
    void calculate_activeStatus_highIdleScore() {
        ConsumptionEvent event = createEvent(45.0, "ACTIVE", 10);

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(25, score.idleScore, "ACTIVE devrait donner score = 25");
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS PEAK SCORE
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculate - consommation normale (pas de pic) donne score peak maximum")
    void calculate_normalConsumption_maxPeakScore() {
        ConsumptionEvent event = createEvent(100.0, "ACTIVE", 10); // < 150W threshold

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(20, score.peakScore, "Pas de pic devrait donner score = 20");
    }

    @Test
    @DisplayName("calculate - pic de consommation donne score peak réduit")
    void calculate_peakConsumption_reducedPeakScore() {
        ConsumptionEvent event = createEvent(200.0, "ACTIVE", 10); // > 150W threshold

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(15, score.peakScore, "Pic devrait donner score = 15");
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS OFF-HOURS SCORE
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculate - travail pendant heures normales donne bon score")
    void calculate_workingHours_maxOffHoursScore() {
        ConsumptionEvent event = createEvent(45.0, "ACTIVE", 10); // 10h = heure de travail

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(25, score.offHoursScore, "Heures de travail devrait donner 25");
    }

    @Test
    @DisplayName("calculate - travail en dehors des heures donne score réduit")
    void calculate_offHours_reducedScore() {
        ConsumptionEvent event = createEvent(45.0, "ACTIVE", 22); // 22h = hors travail

        EcoScore score = calculator.calculate(event, 65.0);

        assertEquals(5, score.offHoursScore, "Hors heures devrait donner 5");
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS GRADES
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculate - score >= 90 donne grade A")
    void calculate_highScore_gradeA() {
        // Config optimale: bas watt, ACTIVE, pas de pic, heures normales
        ConsumptionEvent event = createEvent(40.0, "ACTIVE", 10);

        EcoScore score = calculator.calculate(event, 65.0);

        if (score.score >= 90) {
            assertEquals("A", score.grade);
        }
    }

    @Test
    @DisplayName("calculate - score total est la somme des composants")
    void calculate_totalScoreIsSumOfComponents() {
        ConsumptionEvent event = createEvent(50.0, "ACTIVE", 14);

        EcoScore score = calculator.calculate(event, 65.0);

        int expectedTotal = score.efficiencyScore + score.idleScore + score.peakScore + score.offHoursScore;
        assertEquals(expectedTotal, score.score, "Score total devrait être la somme");
    }

    // ═══════════════════════════════════════════════════════════════
    // HELPER METHODS
    // ═══════════════════════════════════════════════════════════════

    private ConsumptionEvent createEvent(double powerWatts, String status, int hour) {
        ConsumptionEvent event = new ConsumptionEvent();
        event.eventId = UUID.randomUUID();
        event.eventType = "consumption.ingested";
        event.timestamp = LocalDateTime.of(2025, 12, 15, hour, 30, 0);

        event.data = new ConsumptionEvent.Data();
        event.data.deviceId = UUID.randomUUID();
        event.data.companyId = UUID.randomUUID();
        event.data.powerWatts = powerWatts;
        event.data.energyKwh = powerWatts * 0.001;
        event.data.cpuPercent = 35.0;
        event.data.memoryPercent = 50.0;
        event.data.status = status;

        return event;
    }
}
