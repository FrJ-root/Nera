package com.nera.analytics.infrastructure.messaging;

import com.nera.analytics.domain.service.ApplicationAnomalyDetector;
import com.nera.analytics.infrastructure.messaging.dto.AppHighConsumptionEvent;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests d'intégration pour le pipeline Kafka: ConsumptionEvent → Analytics
 * Processing
 * Ces tests vérifient les composants sans nécessiter l'infrastructure complète
 * Quarkus
 */
class ConsumptionProcessingIntegrationTest {

    private ApplicationAnomalyDetector anomalyDetector;

    @BeforeEach
    void setUp() {
        anomalyDetector = new ApplicationAnomalyDetector();
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS CONSUMPTION EVENT PROCESSING
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("ConsumptionEvent - structure valide est correctement parsée")
    void consumptionEvent_validStructure_isParsedCorrectly() {
        ConsumptionEvent event = createSampleConsumptionEvent();

        assertNotNull(event.eventId);
        assertEquals("consumption.ingested", event.eventType);
        assertNotNull(event.data);
        assertNotNull(event.data.deviceId);
        assertNotNull(event.data.companyId);
        assertTrue(event.data.powerWatts > 0);
    }

    @Test
    @DisplayName("ConsumptionEvent - applications sont correctement mappées")
    void consumptionEvent_applications_areCorrectlyMapped() {
        ConsumptionEvent event = createSampleConsumptionEvent();

        assertNotNull(event.data.applications);
        assertFalse(event.data.applications.isEmpty());

        ConsumptionEvent.Application app = event.data.applications.get(0);
        assertEquals("Chrome", app.name);
        assertEquals("BROWSER", app.category);
        assertTrue(app.estimatedPowerWatts > 0);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS ANOMALY DETECTOR INTEGRATION
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("AnomalyDetector - calcul median fonctionne")
    void anomalyDetector_medianCalculation_works() {
        List<Double> values = List.of(10.0, 20.0, 30.0, 40.0, 50.0);

        double median = anomalyDetector.calculateMedian(values);

        assertEquals(30.0, median, 0.001);
    }

    @Test
    @DisplayName("AnomalyDetector - calcul MAD fonctionne")
    void anomalyDetector_madCalculation_works() {
        List<Double> values = List.of(10.0, 20.0, 30.0, 40.0, 50.0);
        double median = 30.0;

        double mad = anomalyDetector.calculateMAD(values, median);

        assertEquals(10.0, mad, 0.001);
    }

    @Test
    @DisplayName("AnomalyDetector - Z-score critique détecte anomalie")
    void anomalyDetector_criticalZScore_detectsAnomaly() {
        double currentValue = 100.0;
        double median = 30.0;
        double mad = 10.0;

        double zScore = anomalyDetector.calculateModifiedZScore(currentValue, median, mad);

        // Z = 0.6745 * (100 - 30) / 10 = 4.72
        assertTrue(zScore >= 3.0, "Z-score " + zScore + " devrait être >= 3 pour anomalie critique");
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS APP HIGH CONSUMPTION EVENT
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("AppHighConsumptionEvent - création via factory method")
    void appHighConsumptionEvent_creationViaFactoryMethod() {
        UUID companyId = UUID.randomUUID();

        AppHighConsumptionEvent event = AppHighConsumptionEvent.create(
                companyId,
                "Chrome",
                "BROWSER",
                45.5,
                30.0,
                51.67,
                25,
                "week");

        assertNotNull(event.eventId);
        assertEquals("analytics.app.high_consumption", event.eventType);
        assertNotNull(event.timestamp);
        assertEquals(companyId, event.data.companyId);
        assertEquals("Chrome", event.data.appName);
        assertEquals("BROWSER", event.data.category);
        assertEquals(45.5, event.data.currentEnergyKwh, 0.001);
        assertEquals(30.0, event.data.expectedEnergyKwh, 0.001);
        assertEquals(51.67, event.data.deviationPercent, 0.01);
        assertEquals(25, event.data.affectedDevices);
        assertEquals("week", event.data.period);
    }

    @Test
    @DisplayName("AppHighConsumptionEvent - conforme au contrat Kafka")
    void appHighConsumptionEvent_conformsToKafkaContract() {
        AppHighConsumptionEvent event = AppHighConsumptionEvent.create(
                UUID.randomUUID(),
                "VS Code",
                "DEVELOPMENT",
                28.3,
                15.0,
                88.67,
                32,
                "month");

        // Vérification structure selon le contrat
        assertNotNull(event.eventId, "eventId requis");
        assertEquals("analytics.app.high_consumption", event.eventType, "eventType doit être correct");
        assertNotNull(event.timestamp, "timestamp requis");

        // Data nested object
        assertNotNull(event.data.companyId, "data.companyId requis");
        assertNotNull(event.data.appName, "data.appName requis");
        assertNotNull(event.data.category, "data.category requis");
        assertTrue(event.data.currentEnergyKwh > 0, "data.currentEnergyKwh requis");
        assertTrue(event.data.expectedEnergyKwh > 0, "data.expectedEnergyKwh requis");
        assertTrue(event.data.deviationPercent > 0, "data.deviationPercent requis");
        assertTrue(event.data.affectedDevices > 0, "data.affectedDevices requis");
        assertNotNull(event.data.period, "data.period requis");
    }

    // ═══════════════════════════════════════════════════════════════
    // SCÉNARIOS D'INTÉGRATION END-TO-END
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Scénario E2E: Consommation event → Z-score → Detection")
    void scenario_consumptionToDetection() {
        // 1. Simuler la réception d'un event de consommation
        ConsumptionEvent event = createSampleConsumptionEvent();

        // 2. Extraire les données d'une application
        ConsumptionEvent.Application chrome = event.data.applications.stream()
                .filter(app -> "Chrome".equals(app.name))
                .findFirst()
                .orElseThrow();

        // 3. Simuler un historique de consommation
        List<Double> history = List.of(10.0, 12.0, 11.0, 10.0, 13.0);

        // 4. Calculer Z-score pour la consommation actuelle (élevée)
        double currentEnergy = 45.5; // Haute consommation anormale
        double median = anomalyDetector.calculateMedian(history);
        double mad = anomalyDetector.calculateMAD(history, median);
        double zScore = anomalyDetector.calculateModifiedZScore(currentEnergy, median, mad);

        // 5. Vérifier que c'est une anomalie critique (Z >= 3)
        assertTrue(zScore >= 3.0, "Devrait être une anomalie critique");

        // 6. Créer l'event de sortie
        double deviationPercent = ((currentEnergy - median) / median) * 100.0;
        AppHighConsumptionEvent outputEvent = AppHighConsumptionEvent.create(
                event.data.companyId,
                chrome.name,
                chrome.category,
                currentEnergy,
                median,
                deviationPercent,
                1, // 1 device affecté
                "week");

        // 7. Vérifier le payload de sortie
        assertEquals("analytics.app.high_consumption", outputEvent.eventType);
        assertEquals(event.data.companyId, outputEvent.data.companyId);
        assertEquals("Chrome", outputEvent.data.appName);
        assertTrue(outputEvent.data.deviationPercent > 300.0, "Déviation devrait être > 300%");
    }

    // ═══════════════════════════════════════════════════════════════
    // HELPER METHODS
    // ═══════════════════════════════════════════════════════════════

    private ConsumptionEvent createSampleConsumptionEvent() {
        ConsumptionEvent event = new ConsumptionEvent();
        event.eventId = UUID.randomUUID();
        event.eventType = "consumption.ingested";
        event.timestamp = LocalDateTime.now();

        event.data = new ConsumptionEvent.Data();
        event.data.recordId = UUID.randomUUID();
        event.data.deviceId = UUID.randomUUID();
        event.data.companyId = UUID.randomUUID();
        event.data.powerWatts = 55.5;
        event.data.energyKwh = 0.055;
        event.data.cpuPercent = 45.5;
        event.data.memoryPercent = 62.0;
        event.data.status = "ACTIVE";

        // Applications
        event.data.applications = new ArrayList<>();

        ConsumptionEvent.Application chrome = new ConsumptionEvent.Application();
        chrome.appUsageId = UUID.randomUUID();
        chrome.name = "Chrome";
        chrome.category = "BROWSER";
        chrome.cpuPercent = 12.8;
        chrome.memoryMb = 2500;
        chrome.estimatedPowerWatts = 15.2;
        chrome.isForeground = false;
        chrome.durationSeconds = 8100;
        event.data.applications.add(chrome);

        ConsumptionEvent.Application vscode = new ConsumptionEvent.Application();
        vscode.appUsageId = UUID.randomUUID();
        vscode.name = "Code";
        vscode.category = "DEVELOPMENT";
        vscode.cpuPercent = 15.2;
        vscode.memoryMb = 1200;
        vscode.estimatedPowerWatts = 18.5;
        vscode.isForeground = true;
        vscode.durationSeconds = 9000;
        event.data.applications.add(vscode);

        // TopApp
        event.data.topApp = new ConsumptionEvent.TopApp();
        event.data.topApp.name = "Code";
        event.data.topApp.cpuPercent = 15.2;

        return event;
    }
}
