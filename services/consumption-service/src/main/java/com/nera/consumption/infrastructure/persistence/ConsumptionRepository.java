package com.nera.consumption.infrastructure.persistence;

import com.nera. consumption.domain.model.ConsumptionRecord;
import io.quarkus. hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise. context.ApplicationScoped;
import java. time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * REPOSITORY: ConsumptionRepository
 *
 * Gère l'accès à la table "consumption_records" dans la base de données.
 */
@ApplicationScoped
public class ConsumptionRepository implements PanacheRepositoryBase<ConsumptionRecord, UUID> {

    /**
     * Trouve tous les enregistrements d'un device
     */
    public List<ConsumptionRecord> findByDeviceId(UUID deviceId) {
        return list("deviceId", deviceId);
    }

    /**
     * Trouve les enregistrements d'un device dans une période donnée
     * Utilisé pour GET /consumption/device/{id}? start=... &end=...
     */
    public List<ConsumptionRecord> findByDeviceIdAndDateRange(
            UUID deviceId,
            LocalDateTime start,
            LocalDateTime end) {
        return list("deviceId = ? 1 and timestamp between ?2 and ? 3",
                deviceId, start, end);
    }

    /**
     * Calcule l'énergie totale consommée par un device dans une période
     */
    public Double sumEnergyByDeviceIdAndDateRange(
            UUID deviceId,
            LocalDateTime start,
            LocalDateTime end) {
        return findByDeviceIdAndDateRange(deviceId, start, end)
                .stream()
                .mapToDouble(r -> r.energyKwh != null ? r.energyKwh :  0.0)
                .sum();
    }
}