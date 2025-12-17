package com.nera. consumption.api.dto;

import com.nera.consumption.domain.model.Device;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util. UUID;

/**
 * DTO: DeviceDTO
 *
 * Utilisé pour les opérations CRUD sur les devices
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDTO {

    private UUID id;
    private String name;
    private String hostname;
    private String osName;
    private String deviceType;
    private String deviceStatus;
    private LocalDateTime lastSeen;
    private UUID userId;
    private UUID companyId;
    private UUID profileId;
    private LocalDateTime createdAt;

    /**
     * Convertit une entité Device en DTO
     */
    public static DeviceDTO from(Device device) {
        return DeviceDTO.builder()
                .id(device.id)
                .name(device.name)
                .hostname(device.hostname)
                .osName(device.osName)
                .deviceType(device.deviceType != null ? device.deviceType. name() : null)
                .deviceStatus(device.deviceStatus != null ? device.deviceStatus.name() : null)
                .lastSeen(device.lastSeen)
                .userId(device.userId)
                .companyId(device. companyId)
                .profileId(device.profile != null ? device. profile.id :  null)
                .createdAt(device.createdAt)
                .build();
    }

    /**
     * DTO pour créer un nouveau device
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateDeviceRequest {
        private String name;
        private String hostname;
        private String osName;
        private String deviceType;
        private UUID userId;
        private UUID companyId;
        private UUID profileId;
    }
}