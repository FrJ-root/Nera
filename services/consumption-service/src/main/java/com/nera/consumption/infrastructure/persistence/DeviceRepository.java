package com.nera.consumption.infrastructure.persistence;

import com.nera. consumption.domain.model.Device;
import io.quarkus.hibernate. orm.panache. PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * REPOSITORY: DeviceRepository
 *
 * Gère l'accès à la table "devices" dans la base de données.
 * Utilise Panache pour simplifier les opérations CRUD.
 */
@ApplicationScoped
public class DeviceRepository implements PanacheRepositoryBase<Device, UUID> {

    /**
     * Trouve tous les devices d'une entreprise
     */
    public List<Device> findByCompanyId(UUID companyId) {
        return list("companyId", companyId);
    }

    /**
     * Trouve tous les devices d'un utilisateur
     */
    public List<Device> findByUserId(UUID userId) {
        return list("userId", userId);
    }

    /**
     * Trouve un device par son hostname
     */
    public Optional<Device> findByHostname(String hostname) {
        return find("hostname", hostname).firstResultOptional();
    }
}