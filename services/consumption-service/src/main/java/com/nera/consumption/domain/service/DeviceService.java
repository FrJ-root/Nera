package com.nera.consumption.domain.service;

import com.nera.consumption.api.dto.ConsumptionDTO;
import com.nera.consumption.api. dto.DeviceDTO;
import com. nera.consumption. domain.model.Device;
import com. nera.consumption. domain.model.DeviceType;
import com.nera. consumption.domain.model.JobProfile;
import com.nera.consumption.infrastructure. persistence.ConsumptionRepository;
import com.nera. consumption.infrastructure.persistence.DeviceRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta. transaction.Transactional;
import org.jboss. logging.Logger;
import java.time. LocalDateTime;
import java.util.List;
import java. util.Optional;
import java.util. UUID;
import java.util.stream. Collectors;

/**
 * SERVICE:  DeviceService
 *
 * Gère les opérations CRUD sur les devices
 * et l'historique de consommation
 */
@ApplicationScoped
public class DeviceService {

    private static final Logger LOG = Logger.getLogger(DeviceService.class);

    @Inject
    DeviceRepository deviceRepository;

    @Inject
    ConsumptionRepository consumptionRepository;

    /**
     * GET /devices - Récupère tous les devices
     */
    public List<DeviceDTO> getAllDevices() {
        LOG.debug("Fetching all devices");
        return deviceRepository. listAll()
                .stream()
                .map(DeviceDTO::from)
                .collect(Collectors.toList());
    }

    /**
     * GET /devices? companyId=xxx - Récupère les devices d'une entreprise
     */
    public List<DeviceDTO> getDevicesByCompanyId(UUID companyId) {
        LOG.debugf("Fetching devices for company:  %s", companyId);
        return deviceRepository.findByCompanyId(companyId)
                .stream()
                .map(DeviceDTO::from)
                .collect(Collectors.toList());
    }

    /**
     * GET /devices/{id} - Récupère un device par son ID
     */
    public Optional<DeviceDTO> getDeviceById(UUID id) {
        LOG. debugf("Fetching device:  %s", id);
        return deviceRepository.findByIdOptional(id)
                .map(DeviceDTO::from);
    }

    /**
     * POST /devices - Crée un nouveau device
     */
    @Transactional
    public DeviceDTO createDevice(DeviceDTO. CreateDeviceRequest request) {
        LOG.infof("Creating new device: %s", request.getName());

        Device device = new Device();
        device.name = request.getName();
        device.hostname = request.getHostname();
        device.osName = request. getOsName();
        device.userId = request.getUserId();
        device.companyId = request.getCompanyId();

        // Parse device type
        if (request.getDeviceType() != null) {
            try {
                device. deviceType = DeviceType.valueOf(request.getDeviceType().toUpperCase());
            } catch (IllegalArgumentException e) {
                device. deviceType = DeviceType.OTHER;
            }
        }

        // Associate profile if provided
        if (request.getProfileId() != null) {
            device. profile = JobProfile. findById(request. getProfileId());
        }

        deviceRepository.persist(device);
        LOG.infof("✅ Created device: %s (ID: %s)", device.name, device.id);

        return DeviceDTO.from(device);
    }

    /**
     * DELETE /devices/{id} - Supprime un device
     */
    @Transactional
    public boolean deleteDevice(UUID id) {
        LOG.infof("Deleting device: %s", id);
        boolean deleted = deviceRepository. deleteById(id);
        if (deleted) {
            LOG.infof("✅ Deleted device: %s", id);
        } else {
            LOG.warnf("Device not found: %s", id);
        }
        return deleted;
    }

    /**
     * PUT /devices/{id} - Met à jour un device
     */
    @Transactional
    public Optional<DeviceDTO> updateDevice(UUID id, DeviceDTO. CreateDeviceRequest request) {
        LOG. infof("Updating device: %s", id);

        return deviceRepository.findByIdOptional(id).map(device -> {
            if (request.getName() != null) {
                device.name = request.getName();
            }
            if (request.getHostname() != null) {
                device.hostname = request. getHostname();
            }
            if (request.getOsName() != null) {
                device.osName = request.getOsName();
            }
            if (request. getDeviceType() != null) {
                try {
                    device.deviceType = DeviceType.valueOf(request.getDeviceType().toUpperCase());
                } catch (IllegalArgumentException e) {
                    device.deviceType = DeviceType.OTHER;
                }
            }
            if (request.getProfileId() != null) {
                device. profile = JobProfile. findById(request. getProfileId());
            }

            deviceRepository.persist(device);
            LOG.infof("✅ Updated device: %s", id);

            return DeviceDTO.from(device);
        });
    }

    /**
     * GET /consumption/device/{id}? start=... &end=...
     * Récupère l'historique de consommation d'un device
     */
    public ConsumptionDTO. ConsumptionHistoryResponse getDeviceConsumptionHistory(
            UUID deviceId,
            LocalDateTime start,
            LocalDateTime end) {

        LOG.infof("Fetching consumption history for device %s from %s to %s",
                deviceId, start, end);

        // Récupérer les enregistrements dans la période
        var records = consumptionRepository.findByDeviceIdAndDateRange(deviceId, start, end);

        // Convertir en DTOs
        List<ConsumptionDTO> data = records.stream()
                .map(ConsumptionDTO:: from)
                .collect(Collectors. toList());

        // Calculer les totaux
        Double totalEnergy = records.stream()
                .mapToDouble(r -> r.energyKwh != null ? r.energyKwh :  0.0)
                .sum();

        Double avgPower = records.stream()
                .mapToDouble(r -> r.powerWatts != null ?  r.powerWatts : 0.0)
                .average()
                .orElse(0.0);

        LOG.infof("Found %d records, total energy: %.4f kWh, avg power: %.2f W",
                records. size(), totalEnergy, avgPower);

        // Construire la réponse
        return ConsumptionDTO. ConsumptionHistoryResponse.builder()
                .deviceId(deviceId)
                .start(start)
                .end(end)
                .data(data)
                .totalEnergyKwh(totalEnergy)
                .averagePowerWatts(avgPower)
                .recordCount(records.size())
                .build();
    }
}