package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.Anomaly;
import com.nera.analytics.domain.model.AnomalySeverity;
import com.nera.analytics.domain.model.AnomalyType;
import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.infrastructure.messaging.dto.AppHighConsumptionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Détection d'anomalies via Z-score MAD (Median Absolute Deviation)
 * Plus robuste que l'écart-type car résistant aux outliers.
 * 
 * Formule: Modified Z-score = 0.6745 × (Xi - médiane) / MAD
 * où MAD = median(|Xi - median(X)|)
 */
@ApplicationScoped
public class ApplicationAnomalyDetector {

    private static final Logger LOG = Logger.getLogger(ApplicationAnomalyDetector.class);

    // Constante pour le Z-score modifié (facteur de normalisation)
    private static final double MAD_CONSTANT = 0.6745;

    @ConfigProperty(name = "analytics.anomaly.zscore-warning", defaultValue = "2.0")
    double zscoreWarningThreshold;

    @ConfigProperty(name = "analytics.anomaly.zscore-critical", defaultValue = "3.0")
    double zscoreCriticalThreshold;

    @ConfigProperty(name = "analytics.anomaly.min-data-points", defaultValue = "5")
    int minDataPoints;

    /**
     * Analyse les applications d'une company et détecte les anomalies de haute
     * consommation.
     * Retourne une liste d'events à publier sur Kafka.
     */
    @Transactional
    public List<AppHighConsumptionEvent> detectHighConsumptionAnomalies(UUID companyId, String currentPeriod) {
        List<AppHighConsumptionEvent> anomalyEvents = new ArrayList<>();

        // Récupérer toutes les données d'analytics de cette company
        List<ApplicationAnalytics> allAnalytics = ApplicationAnalytics
                .find("companyId = ?1", companyId)
                .list();

        // Regrouper par appName
        Map<String, List<ApplicationAnalytics>> byApp = allAnalytics.stream()
                .collect(Collectors.groupingBy(a -> a.appName));

        for (Map.Entry<String, List<ApplicationAnalytics>> entry : byApp.entrySet()) {
            String appName = entry.getKey();
            List<ApplicationAnalytics> appHistory = entry.getValue();

            Optional<AppHighConsumptionEvent> anomaly = analyzeAppConsumption(
                    appName, companyId, appHistory, currentPeriod);

            anomaly.ifPresent(anomalyEvents::add);
        }

        return anomalyEvents;
    }

    /**
     * Analyse la consommation d'une application spécifique et détecte si c'est une
     * anomalie.
     */
    private Optional<AppHighConsumptionEvent> analyzeAppConsumption(
            String appName, UUID companyId, List<ApplicationAnalytics> history, String currentPeriod) {

        // Besoin d'un minimum de données pour calculer le Z-score
        if (history.size() < minDataPoints) {
            LOG.debugf("Pas assez de données pour %s (requis: %d, disponible: %d)",
                    appName, minDataPoints, history.size());
            return Optional.empty();
        }

        // Extraire les valeurs d'énergie
        List<Double> energyValues = history.stream()
                .map(a -> a.totalEnergyKwh)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (energyValues.size() < minDataPoints) {
            return Optional.empty();
        }

        // Calculer la médiane
        double median = calculateMedian(energyValues);

        // Calculer le MAD
        double mad = calculateMAD(energyValues, median);

        if (mad == 0) {
            // MAD = 0 signifie toutes les valeurs sont identiques, pas d'anomalie
            return Optional.empty();
        }

        // Trouver la valeur actuelle (dernière période)
        Optional<ApplicationAnalytics> currentOpt = history.stream()
                .filter(a -> currentPeriod.equals(a.period))
                .findFirst();

        if (currentOpt.isEmpty()) {
            return Optional.empty();
        }

        ApplicationAnalytics current = currentOpt.get();
        double currentEnergy = current.totalEnergyKwh != null ? current.totalEnergyKwh : 0.0;

        // Calculer le Z-score modifié
        double zScore = calculateModifiedZScore(currentEnergy, median, mad);

        LOG.infof("📊 Z-score pour %s: %.2f (median=%.2f, MAD=%.2f, current=%.2f)",
                appName, zScore, median, mad, currentEnergy);

        // Détecter l'anomalie selon le seuil
        if (zScore >= zscoreCriticalThreshold) {
            // Calculer le pourcentage de déviation
            double deviationPercent = ((currentEnergy - median) / median) * 100.0;

            // Compter les devices affectés
            int affectedDevices = (int) history.stream()
                    .filter(a -> currentPeriod.equals(a.period))
                    .map(a -> a.deviceId)
                    .distinct()
                    .count();

            // Récupérer la catégorie
            String category = current.appCategory != null ? current.appCategory : "UNKNOWN";

            // Sauvegarder l'anomalie en BDD
            saveAnomaly(current, zScore, deviationPercent, AnomalySeverity.CRITICAL);

            LOG.warnf("🚨 ANOMALIE CRITIQUE détectée: %s (Z=%.2f, déviation=%.1f%%)",
                    appName, zScore, deviationPercent);

            return Optional.of(AppHighConsumptionEvent.create(
                    companyId,
                    appName,
                    category,
                    currentEnergy,
                    median, // expected = médiane historique
                    deviationPercent,
                    affectedDevices,
                    "week" // Période fixe pour l'instant
            ));

        } else if (zScore >= zscoreWarningThreshold) {
            double deviationPercent = ((currentEnergy - median) / median) * 100.0;
            saveAnomaly(current, zScore, deviationPercent, AnomalySeverity.WARNING);
            LOG.warnf("⚠️ ANOMALIE WARNING: %s (Z=%.2f)", appName, zScore);
        }

        return Optional.empty();
    }

    /**
     * Calcule la médiane d'une liste de valeurs.
     */
    public double calculateMedian(List<Double> values) {
        List<Double> sorted = values.stream().sorted().collect(Collectors.toList());
        int size = sorted.size();

        if (size % 2 == 0) {
            return (sorted.get(size / 2 - 1) + sorted.get(size / 2)) / 2.0;
        } else {
            return sorted.get(size / 2);
        }
    }

    /**
     * Calcule le MAD (Median Absolute Deviation).
     * MAD = median(|Xi - median(X)|)
     */
    public double calculateMAD(List<Double> values, double median) {
        List<Double> absoluteDeviations = values.stream()
                .map(v -> Math.abs(v - median))
                .collect(Collectors.toList());

        return calculateMedian(absoluteDeviations);
    }

    /**
     * Calcule le Z-score modifié.
     * Modified Z-score = 0.6745 × (Xi - médiane) / MAD
     */
    public double calculateModifiedZScore(double value, double median, double mad) {
        return MAD_CONSTANT * (value - median) / mad;
    }

    /**
     * Sauvegarde l'anomalie détectée en base de données.
     */
    @Transactional
    void saveAnomaly(ApplicationAnalytics appAnalytics, double zScore,
            double deviationPercent, AnomalySeverity severity) {
        Anomaly anomaly = new Anomaly();
        anomaly.deviceId = appAnalytics.deviceId;
        anomaly.companyId = appAnalytics.companyId;
        anomaly.appName = appAnalytics.appName;
        anomaly.category = appAnalytics.appCategory;
        anomaly.type = AnomalyType.APP_HIGH_USAGE;
        anomaly.severity = severity;
        anomaly.currentValue = appAnalytics.totalEnergyKwh;
        anomaly.zScore = zScore;
        anomaly.deviationPercent = deviationPercent;
        anomaly.period = appAnalytics.period;
        anomaly.detectedAt = LocalDateTime.now();
        anomaly.persist();
    }
}
