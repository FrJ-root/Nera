package com.nera.consumption.infrastructure.persistence;

import com.nera. consumption.domain.model.ApplicationUsage;
import io.quarkus.hibernate. orm.panache. PanacheRepositoryBase;
import jakarta.enterprise.context. ApplicationScoped;
import java.util. List;
import java.util.UUID;

/**
 * REPOSITORY: ApplicationUsageRepository
 *
 * Gère l'accès à la table "application_usages" dans la base de données.
 */
@ApplicationScoped
public class ApplicationUsageRepository implements PanacheRepositoryBase<ApplicationUsage, UUID> {

    /**
     * Trouve toutes les utilisations d'applications d'un device
     */
    public List<ApplicationUsage> findByDeviceId(UUID deviceId) {
        return list("deviceId", deviceId);
    }

    /**
     * Trouve les applications d'un enregistrement de consommation
     */
    public List<ApplicationUsage> findByConsumptionRecordId(UUID recordId) {
        return list("consumptionRecord.id", recordId);
    }

    /**
     * Trouve les utilisations d'une application spécifique
     */
    public List<ApplicationUsage> findByAppName(String appName) {
        return list("appName", appName);
    }
}