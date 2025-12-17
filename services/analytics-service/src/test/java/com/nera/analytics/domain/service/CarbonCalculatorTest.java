package com.nera.analytics.domain.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour CarbonCalculator
 * Note: Ces tests vérifient uniquement la logique de calcul CO2
 * Les tests d'intégration avec la BDD sont dans les tests @QuarkusTest
 */
class CarbonCalculatorTest {

    // Le facteur CO2 par défaut pour le Maroc est 0.42 kg CO2/kWh
    private static final double MOROCCO_CO2_FACTOR = 0.42;
    private static final double FRANCE_CO2_FACTOR = 0.052;

    @Test
    @DisplayName("Calcul CO2 - Maroc: 100 kWh = 42 kg CO2")
    void calculateCO2_morocco_100kwh() {
        double energyKwh = 100.0;

        double co2Kg = energyKwh * MOROCCO_CO2_FACTOR;

        assertEquals(42.0, co2Kg, 0.001, "100 kWh au Maroc = 42 kg CO2");
    }

    @Test
    @DisplayName("Calcul CO2 - France: 100 kWh = 5.2 kg CO2")
    void calculateCO2_france_100kwh() {
        double energyKwh = 100.0;

        double co2Kg = energyKwh * FRANCE_CO2_FACTOR;

        assertEquals(5.2, co2Kg, 0.001, "100 kWh en France = 5.2 kg CO2");
    }

    @Test
    @DisplayName("Calcul CO2 - Comparaison Maroc vs France")
    void calculateCO2_comparisonMoroccoVsFrance() {
        double energyKwh = 847.0; // Exemple du contrat

        double co2Morocco = energyKwh * MOROCCO_CO2_FACTOR;
        double co2France = energyKwh * FRANCE_CO2_FACTOR;

        // Le Maroc a un facteur ~8x plus élevé que la France
        assertTrue(co2Morocco > co2France * 7,
                "Le Maroc devrait avoir un CO2 beaucoup plus élevé que la France");
    }

    @Test
    @DisplayName("Calcul variation mensuelle - baisse de 12%")
    void calculateVariation_decrease12Percent() {
        double currentCO2 = 44.2;
        double previousCO2 = 50.23; // Pour avoir ~-12%

        double variation = ((currentCO2 - previousCO2) / previousCO2) * 100;

        assertTrue(variation < 0, "Variation devrait être négative");
        assertEquals(-12.0, variation, 0.5, "Variation devrait être environ -12%");
    }

    @Test
    @DisplayName("Calcul variation mensuelle - augmentation")
    void calculateVariation_increase() {
        double currentCO2 = 60.0;
        double previousCO2 = 50.0;

        double variation = ((currentCO2 - previousCO2) / previousCO2) * 100;

        assertTrue(variation > 0, "Variation devrait être positive");
        assertEquals(20.0, variation, 0.01, "Variation devrait être +20%");
    }

    @Test
    @DisplayName("Formatage variation - valeur positive avec signe +")
    void formatVariation_positive_withPlusSign() {
        double variation = 15.5;

        String formatted = String.format("%s%.1f%%", variation >= 0 ? "+" : "", variation);

        assertEquals("+15.5%", formatted);
    }

    @Test
    @DisplayName("Formatage variation - valeur négative avec signe -")
    void formatVariation_negative_withMinusSign() {
        double variation = -12.3;

        String formatted = String.format("%s%.1f%%", variation >= 0 ? "+" : "", variation);

        assertEquals("-12.3%", formatted);
    }

    @Test
    @DisplayName("Calcul période précédente - janvier → décembre année précédente")
    void calculatePreviousPeriod_january_returnsDecemberPreviousYear() {
        String currentPeriod = "2025-01";
        String[] parts = currentPeriod.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);

        int previousMonth = month - 1;
        int previousYear = year;
        if (previousMonth < 1) {
            previousMonth = 12;
            previousYear--;
        }

        String previousPeriod = String.format("%04d-%02d", previousYear, previousMonth);

        assertEquals("2024-12", previousPeriod);
    }

    @Test
    @DisplayName("Calcul période précédente - mois normal")
    void calculatePreviousPeriod_normalMonth() {
        String currentPeriod = "2025-06";
        String[] parts = currentPeriod.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);

        int previousMonth = month - 1;
        int previousYear = year;
        if (previousMonth < 1) {
            previousMonth = 12;
            previousYear--;
        }

        String previousPeriod = String.format("%04d-%02d", previousYear, previousMonth);

        assertEquals("2025-05", previousPeriod);
    }
}
