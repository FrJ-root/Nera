package com.nera. consumption.domain.service;

import com. nera.consumption. api.dto.IngestRequest;
import com.nera. consumption.api.dto.IngestResponse;
import com.nera.consumption.domain.model.*;
import com.nera.consumption.infrastructure.messaging.ConsumptionEventProducer;
import com.nera.consumption.infrastructure.persistence. ConsumptionRepository;
import com. nera.consumption. infrastructure.persistence.DeviceRepository;
import jakarta.enterprise.context. ApplicationScoped;
import jakarta.inject. Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging. Logger;
import java.time.LocalDateTime;
import java. util. UUID;

/**
 * SERVICE: IngestionService
 *
 * Contient toute la logique pour:
 * 1. Recevoir les données de l'Agent
 * 2. Calculer l'énergie en kWh
 * 3. Stocker en base de données
 * 4. Envoyer l'événement Kafka
 *
 * C'est le cœur de votre service !
 */
@ApplicationScoped
public class IngestionService {

    private static final Logger LOG = Logger.getLogger(IngestionService.class);

    /**
     * Intervalle de collecte de l'Agent en heures
     * 30 secondes = 30/3600 = 0.00833 heures
     */
    private static final double COLLECTION_INTERVAL_HOURS = 30.0 / 3600.0;

    @Inject
    ConsumptionRepository consumptionRepository;

    @Inject
    DeviceRepository deviceRepository;

    @Inject
    ConsumptionEventProducer eventProducer;

    /**
     * MÉTHODE PRINCIPALE: Traite les données envoyées par l'Agent
     *
     * @param request Les données envoyées par l'Agent
     * @param deviceId ID du device (validé par Auth Service)
     * @param companyId ID de l'entreprise (validé par Auth Service)
     * @return IngestResponse avec le statut et l'ID de l'enregistrement
     */
    @Transactional
    public IngestResponse ingestData(IngestRequest request, UUID deviceId, UUID companyId) {
        try {
            LOG. infof("📥 Processing ingest for device:  %s", deviceId);

            // ============================================
            // ÉTAPE 1: Calculer la puissance et l'énergie
            // ============================================
            Double powerWatts = 0.0;
            if (request.getPower() != null && request.getPower().getEstimatedWatts() != null) {
                powerWatts = request.getPower().getEstimatedWatts();
            }

            // Calcul de l'énergie:  E = P × t
            // energyKwh = (watts × heures) / 1000
            Double energyKwh = calculateEnergyKwh(powerWatts);

            // ============================================
            // ÉTAPE 2: Créer l'enregistrement de consommation
            // ============================================
            ConsumptionRecord record = new ConsumptionRecord();
            record. deviceId = deviceId;
            record.timestamp = request.getTimestamp() != null ?
                    request.getTimestamp() : LocalDateTime.now();
            record.powerWatts = powerWatts;
            record.energyKwh = energyKwh;
            record.status = "ACTIVE";

            // Données CPU
            if (request.getCpu() != null && request.getCpu().getUsagePercent() != null) {
                record.cpuPercent = request.getCpu().getUsagePercent();
            }

            // Données mémoire
            if (request.getMemory() != null && request.getMemory().getUsagePercent() != null) {
                record. memoryPercent = request.getMemory().getUsagePercent();
            }

            // ============================================
            // ÉTAPE 3: Traiter les applications
            // ============================================
            int appsCount = 0;
            if (request.getApplications() != null && !request.getApplications().isEmpty()) {
                for (IngestRequest.ApplicationData appData : request.getApplications()) {
                    ApplicationUsage appUsage = createApplicationUsage(appData, deviceId);
                    record. addApplication(appUsage);
                    appsCount++;
                }
            }

            // ============================================
            // ÉTAPE 4: Sauvegarder en base de données
            // ============================================
            consumptionRepository.persist(record);
            LOG.infof("💾 Saved consumption record: %s", record.id);

            // ============================================
            // ÉTAPE 5: Mettre à jour le statut du device
            // ============================================
            updateDeviceStatus(deviceId);

            // ============================================
            // ÉTAPE 6: Envoyer l'événement Kafka
            // ============================================
            eventProducer.sendConsumptionIngestedEvent(record, companyId);

            // ============================================
            // ÉTAPE 7: Retourner la réponse
            // ============================================
            LOG.infof("✅ Ingest complete:  device=%s, power=%.2fW, energy=%. 6fkWh, apps=%d",
                    deviceId, powerWatts, energyKwh, appsCount);

            return IngestResponse.accepted(record.id. toString(), energyKwh, appsCount);

        } catch (Exception e) {
            LOG.errorf(e, "❌ Failed to ingest data for device %s", deviceId);
            return IngestResponse.error("Failed to process data:  " + e.getMessage());
        }
    }

    /**
     * Calcule l'énergie en kWh
     *
     * Formule: E = P × t
     * - E = énergie en kWh
     * - P = puissance en Watts
     * - t = temps en heures
     *
     * Exemple:
     * - Puissance:  100W
     * - Durée: 30 secondes = 0.00833 heures
     * - Énergie:  (100 × 0.00833) / 1000 = 0.000833 kWh
     */
    public Double calculateEnergyKwh(Double powerWatts) {
        if (powerWatts == null || powerWatts <= 0) {
            return 0.0;
        }
        return (powerWatts * COLLECTION_INTERVAL_HOURS) / 1000.0;
    }

    /**
     * Crée un ApplicationUsage à partir des données reçues
     */
    public  ApplicationUsage createApplicationUsage(IngestRequest. ApplicationData appData, UUID deviceId) {
        ApplicationUsage appUsage = new ApplicationUsage();
        appUsage. deviceId = deviceId;
        appUsage.appName = appData. getName();
        appUsage.appCategory = parseCategory(appData.getCategory());
        appUsage.cpuPercent = appData.getCpuPercent();
        appUsage.memoryMb = appData.getMemoryMb();
        appUsage.estimatedPowerWatts = appData.getEstimatedPowerWatts();
        appUsage. isForeground = appData.getIsForeground();
        appUsage.durationSeconds = appData.getDurationSeconds() != null ?
                appData. getDurationSeconds().intValue() : null;
        return appUsage;
    }

    /**
     * Parse la catégorie d'application
     */
    public ApplicationCategory parseCategory(String category) {
        if (category == null || category.isEmpty()) {
            return ApplicationCategory.OTHER;
        }
        try {
            return ApplicationCategory.valueOf(category.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ApplicationCategory.OTHER;
        }
    }

    /**
     * Met à jour le statut du device (lastSeen, status)
     */
    @Transactional
    public void updateDeviceStatus(UUID deviceId) {
        deviceRepository.findByIdOptional(deviceId).ifPresent(device -> {
            device.lastSeen = LocalDateTime.now();
            device.deviceStatus = DeviceStatus.ACTIVE;
            deviceRepository.persist(device);
            LOG.debugf("Updated device status: %s -> ACTIVE", deviceId);
        });
    }
}