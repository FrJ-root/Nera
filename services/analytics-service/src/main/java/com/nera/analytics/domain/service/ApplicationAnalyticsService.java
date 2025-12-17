package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.infrastructure.messaging.dto.ConsumptionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ApplicationAnalyticsService {

    // Ce service gère la mise à jour des statistiques d'utilisation des applications.

    @Transactional
    public void processApplicationUsage(ConsumptionEvent.Data data) {
        if (data.applications == null || data.applications.isEmpty()) {
            return; // Pas d'applications dans cet événement, on ne fait rien.
        }

        // On définit la période d'agrégation (ex: "2025-12" pour le mois)
        String currentPeriod = data.timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM"));

        for (ConsumptionEvent.Application appUsage : data.applications) {

            // On cherche s'il existe déjà une entrée pour cette application, sur ce device, pour ce mois.
            // C'est plus précis que de chercher juste par nom d'app.
            Optional<ApplicationAnalytics> existingRecord = ApplicationAnalytics
                    .find("appName = ?1 and deviceId = ?2 and period = ?3",
                            appUsage.name, data.deviceId, currentPeriod)
                    .firstResultOptional();

            if (existingRecord.isPresent()) {
                // MISE À JOUR : L'enregistrement existe, on ajoute les nouvelles valeurs.
                ApplicationAnalytics analytics = existingRecord.get();
                updateExistingRecord(analytics, appUsage);
            } else {
                // CRÉATION : C'est la première fois qu'on voit cette app ce mois-ci.
                ApplicationAnalytics newAnalytics = createNewRecord(appUsage, data, currentPeriod);
                newAnalytics.persist();
            }
        }
    }

    private void updateExistingRecord(ApplicationAnalytics analytics, ConsumptionEvent.Application appUsage) {
        analytics.totalUsageSeconds += appUsage.durationSeconds;

        // Energie (kWh) = Puissance (kW) * Temps (heures)
        double energyConsumedKwh = (appUsage.estimatedPowerWatts / 1000.0) * (appUsage.durationSeconds / 3600.0);
        analytics.totalEnergyKwh += energyConsumedKwh;

        // On pourrait aussi calculer une moyenne de la puissance, etc.
        analytics.sessionCount += 1; // Chaque message est considéré comme une "session" d'usage
        analytics.calculatedAt = LocalDateTime.now();
    }

    private ApplicationAnalytics createNewRecord(ConsumptionEvent.Application appUsage, ConsumptionEvent.Data data, String period) {
        ApplicationAnalytics newAnalytics = new ApplicationAnalytics();
        newAnalytics.appName = appUsage.name;
        newAnalytics.appCategory = appUsage.category;
        newAnalytics.deviceId = data.deviceId;
        newAnalytics.companyId = data.companyId; // On récupère l'ID de la compagnie
        newAnalytics.period = period;

        newAnalytics.totalUsageSeconds = appUsage.durationSeconds;
        double energyConsumedKwh = (appUsage.estimatedPowerWatts / 1000.0) * (appUsage.durationSeconds / 3600.0);
        newAnalytics.totalEnergyKwh = energyConsumedKwh;

        newAnalytics.sessionCount = 1;
        newAnalytics.calculatedAt = LocalDateTime.now();

        return newAnalytics;
    }
}