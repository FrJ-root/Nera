package com.nera.consumption.api.dto;

import com.nera.consumption.domain.model.Device;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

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
    private ProfileDTO profile;
    private LocalDateTime createdAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProfileDTO {
        private UUID id;
        private String name;
        private Double expectedPowerWatts;
    }

    public static DeviceDTO from(Device device) {
        ProfileDTO profileDTO = null;
        if (device.profile != null) {
            profileDTO = ProfileDTO.builder()
                    .id(device.profile.id)
                    .name(device.profile.name)
                    .expectedPowerWatts(device.profile.baselinePowerWatts)
                    .build();
        }

        return DeviceDTO.builder()
                .id(device.id)
                .name(device.name)
                .hostname(device.hostname)
                .osName(device.osName)
                .deviceType(device.deviceType != null ? device.deviceType.name() : null)
                .deviceStatus(device.deviceStatus != null ? device.deviceStatus.name() : null)
                .lastSeen(device.lastSeen)
                .userId(device.userId)
                .companyId(device.companyId)
                .profile(profileDTO)
                .createdAt(device.createdAt)
                .build();
    }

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