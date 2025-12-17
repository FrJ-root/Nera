package com.nera.consumption.api.dto;

import com.nera.consumption.domain.model.ApplicationUsage;
import com.nera. consumption.domain.model.ConsumptionRecord;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok. Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java. util.List;
import java.util. UUID;
import java.util. stream.Collectors;

/**
 * DTO: ConsumptionDTO
 *
 * Utilisé pour retourner les données de consommation via l'API
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsumptionDTO {

    private UUID id;
    private UUID deviceId;
    private LocalDateTime timestamp;
    private Double powerWatts;
    private Double energyKwh;
    private Double cpuPercent;
    private Double memoryPercent;
    private String status;
    private List<ApplicationDTO> applications;

    /**
     * Convertit une entité ConsumptionRecord en DTO
     */
    public static ConsumptionDTO from(ConsumptionRecord record) {
        return ConsumptionDTO.builder()
                .id(record.id)
                .deviceId(record.deviceId)
                .timestamp(record.timestamp)
                .powerWatts(record. powerWatts)
                .energyKwh(record.energyKwh)
                .cpuPercent(record.cpuPercent)
                .memoryPercent(record.memoryPercent)
                .status(record.status)
                .applications(record.applications. stream()
                        .map(ApplicationDTO::from)
                        .collect(Collectors.toList()))
                .build();
    }

    /**
     * DTO pour une application
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApplicationDTO {
        private UUID id;
        private String appName;
        private String appCategory;
        private Double cpuPercent;
        private Long memoryMb;
        private Double estimatedPowerWatts;
        private Boolean isForeground;
        private Integer durationSeconds;

        public static ApplicationDTO from(ApplicationUsage app) {
            return ApplicationDTO.builder()
                    .id(app.id)
                    . appName(app. appName)
                    .appCategory(app.appCategory != null ? app.appCategory.name() : null)
                    .cpuPercent(app.cpuPercent)
                    .memoryMb(app.memoryMb)
                    .estimatedPowerWatts(app.estimatedPowerWatts)
                    . isForeground(app.isForeground)
                    .durationSeconds(app.durationSeconds)
                    . build();
        }
    }

    /**
     * Réponse pour l'historique de consommation
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ConsumptionHistoryResponse {
        private UUID deviceId;
        private LocalDateTime start;
        private LocalDateTime end;
        private List<ConsumptionDTO> data;
        private Double totalEnergyKwh;
        private Double averagePowerWatts;
        private Integer recordCount;
    }
}