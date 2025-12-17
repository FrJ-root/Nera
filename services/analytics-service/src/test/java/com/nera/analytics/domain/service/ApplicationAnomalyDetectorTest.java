package com.nera.analytics.domain.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour ApplicationAnomalyDetector
 * Vérifie les calculs Z-score MAD (Median Absolute Deviation)
 */
class ApplicationAnomalyDetectorTest {

    private ApplicationAnomalyDetector detector;

    @BeforeEach
    void setUp() {
        detector = new ApplicationAnomalyDetector();
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS MEDIAN
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculateMedian - liste impaire retourne l'élément central")
    void calculateMedian_oddSize_returnsCentralElement() {
        List<Double> values = Arrays.asList(1.0, 3.0, 5.0, 7.0, 9.0);

        double median = detector.calculateMedian(values);

        assertEquals(5.0, median, 0.001);
    }

    @Test
    @DisplayName("calculateMedian - liste paire retourne la moyenne des deux centraux")
    void calculateMedian_evenSize_returnsAverageOfTwoCentralElements() {
        List<Double> values = Arrays.asList(1.0, 2.0, 3.0, 4.0);

        double median = detector.calculateMedian(values);

        assertEquals(2.5, median, 0.001);
    }

    @Test
    @DisplayName("calculateMedian - liste non triée est triée automatiquement")
    void calculateMedian_unsortedList_sortsAutomatically() {
        List<Double> values = Arrays.asList(9.0, 1.0, 5.0, 3.0, 7.0);

        double median = detector.calculateMedian(values);

        assertEquals(5.0, median, 0.001);
    }

    @Test
    @DisplayName("calculateMedian - un seul élément retourne cet élément")
    void calculateMedian_singleElement_returnsThatElement() {
        List<Double> values = Arrays.asList(42.0);

        double median = detector.calculateMedian(values);

        assertEquals(42.0, median, 0.001);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS MAD (Median Absolute Deviation)
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculateMAD - valeurs uniformes retournent MAD=0")
    void calculateMAD_uniformValues_returnsZero() {
        List<Double> values = Arrays.asList(5.0, 5.0, 5.0, 5.0, 5.0);
        double median = 5.0;

        double mad = detector.calculateMAD(values, median);

        assertEquals(0.0, mad, 0.001);
    }

    @Test
    @DisplayName("calculateMAD - valeurs symétriques autour de la médiane")
    void calculateMAD_symmetricValues_calculatesCorrectly() {
        // Valeurs: 1, 3, 5, 7, 9 → median = 5
        // Déviations absolues: |1-5|=4, |3-5|=2, |5-5|=0, |7-5|=2, |9-5|=4
        // Triées: 0, 2, 2, 4, 4 → MAD = 2
        List<Double> values = Arrays.asList(1.0, 3.0, 5.0, 7.0, 9.0);
        double median = 5.0;

        double mad = detector.calculateMAD(values, median);

        assertEquals(2.0, mad, 0.001);
    }

    @Test
    @DisplayName("calculateMAD - valeurs avec outlier")
    void calculateMAD_withOutlier_robustCalculation() {
        // Valeurs: 1, 2, 2, 2, 100 → median = 2
        // Déviations: |1-2|=1, |2-2|=0, |2-2|=0, |2-2|=0, |100-2|=98
        // Triées: 0, 0, 0, 1, 98 → MAD = 0
        List<Double> values = Arrays.asList(1.0, 2.0, 2.0, 2.0, 100.0);
        double median = 2.0;

        double mad = detector.calculateMAD(values, median);

        assertEquals(0.0, mad, 0.001);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS MODIFIED Z-SCORE
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("calculateModifiedZScore - valeur égale à la médiane retourne 0")
    void calculateModifiedZScore_valueEqualsMedian_returnsZero() {
        double value = 10.0;
        double median = 10.0;
        double mad = 2.0;

        double zScore = detector.calculateModifiedZScore(value, median, mad);

        assertEquals(0.0, zScore, 0.001);
    }

    @Test
    @DisplayName("calculateModifiedZScore - valeur supérieure génère Z-score positif")
    void calculateModifiedZScore_valueAboveMedian_returnsPositive() {
        double value = 20.0;
        double median = 10.0;
        double mad = 2.0;
        // Z = 0.6745 * (20 - 10) / 2 = 0.6745 * 5 = 3.3725

        double zScore = detector.calculateModifiedZScore(value, median, mad);

        assertTrue(zScore > 0);
        assertEquals(3.3725, zScore, 0.001);
    }

    @Test
    @DisplayName("calculateModifiedZScore - valeur inférieure génère Z-score négatif")
    void calculateModifiedZScore_valueBelowMedian_returnsNegative() {
        double value = 5.0;
        double median = 10.0;
        double mad = 2.0;
        // Z = 0.6745 * (5 - 10) / 2 = 0.6745 * (-2.5) = -1.68625

        double zScore = detector.calculateModifiedZScore(value, median, mad);

        assertTrue(zScore < 0);
        assertEquals(-1.68625, zScore, 0.001);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS SCÉNARIOS RÉELS
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Scénario: consommation normale ne génère pas d'anomalie")
    void scenario_normalConsumption_noAnomaly() {
        // Historique de consommation Chrome: 10, 12, 11, 10, 13 kWh
        List<Double> history = Arrays.asList(10.0, 12.0, 11.0, 10.0, 13.0);
        double currentConsumption = 12.5; // Légèrement au-dessus

        double median = detector.calculateMedian(history);
        double mad = detector.calculateMAD(history, median);
        double zScore = detector.calculateModifiedZScore(currentConsumption, median, mad);

        // Z-score devrait être faible (< 2)
        assertTrue(Math.abs(zScore) < 2.0,
                "Z-score " + zScore + " devrait être < 2 pour une consommation normale");
    }

    @Test
    @DisplayName("Scénario: consommation anormalement élevée génère Z-score critique")
    void scenario_highConsumption_criticalAnomaly() {
        // Historique de consommation Chrome: 10, 12, 11, 10, 13 kWh
        List<Double> history = Arrays.asList(10.0, 12.0, 11.0, 10.0, 13.0);
        double currentConsumption = 45.5; // Très élevé!

        double median = detector.calculateMedian(history);
        double mad = detector.calculateMAD(history, median);
        double zScore = detector.calculateModifiedZScore(currentConsumption, median, mad);

        // Z-score devrait être >= 3 (critique)
        assertTrue(zScore >= 3.0,
                "Z-score " + zScore + " devrait être >= 3 pour une consommation anormale");
    }

    @Test
    @DisplayName("Scénario: données énergétiques réelles du contrat")
    void scenario_contractExample() {
        // Exemple du contrat: currentEnergyKwh: 45.5, expectedEnergyKwh: 30.0
        // Simulons un historique où 30 kWh est la médiane
        List<Double> history = Arrays.asList(28.0, 29.0, 30.0, 31.0, 32.0);
        double currentConsumption = 45.5;

        double median = detector.calculateMedian(history); // 30.0
        double mad = detector.calculateMAD(history, median); // 1.0
        double zScore = detector.calculateModifiedZScore(currentConsumption, median, mad);

        // Déviation: (45.5 - 30) / 30 * 100 = 51.67%
        double deviationPercent = ((currentConsumption - median) / median) * 100.0;

        assertEquals(30.0, median, 0.001);
        assertTrue(zScore > 3.0, "Z-score devrait être critique");
        assertTrue(deviationPercent > 50.0, "Déviation devrait être > 50%");
    }
}
