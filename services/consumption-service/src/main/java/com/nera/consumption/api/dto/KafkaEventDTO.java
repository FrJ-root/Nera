package com.nera. consumption.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time. LocalDateTime;
import java.util. List;
import java.util. UUID;

/**
 * DTO:  KafkaEventDTO
 *
 * Structure de l'événement Kafka "consumption. ingested"
 * Envoyé à DEV 3 (Analytics Service) après chaque ingestion
 *
 * Exemple:
 * {
 *   "eventId": "uuid-event",
 *   "eventType": "consumption. ingested",
 *   "timestamp": "2025-12-15T16:00:00",
 *   "data": {
 *     "recordId": "uuid-record",
 *     "deviceId":  "uuid-device",
 *     "companyId": "uuid-company",
 *     "powerWatts": 55.5,
 *     "energyKwh":  0.055,
 *     "cpuPercent": 45.5,
 *     "memoryPercent": 62.0,
 *     "status": "ACTIVE",
 *     "applications": [... ],
 *     "topApp": { "name": "Code", "cpuPercent": 15.2 }
 *   }
 * }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KafkaEventDTO {

    private String eventId;
    private String eventType;
    private LocalDateTime timestamp;
    private ConsumptionEventData data;

    /**
     * Données de l'événement
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ConsumptionEventData {
        private String recordId;
        private String deviceId;
        private String companyId;
        private LocalDateTime timestamp;
        private Double powerWatts;
        private Double energyKwh;
        private Double cpuPercent;
        private Double memoryPercent;
        private String status;
        private List<ApplicationEventData> applications;
        private TopAppData topApp;
    }

    /**
     * Données d'une application dans l'événement
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApplicationEventData {
        private String appUsageId;
        private String name;
        private String category;
        private Double cpuPercent;
        private Long memoryMb;
        private Double estimatedPowerWatts;
        private Boolean isForeground;
        private Integer durationSeconds;
    }

    /**
     * Application qui consomme le plus de CPU
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TopAppData {
        private String name;
        private Double cpuPercent;
    }

    /**
     * Factory method pour créer un événement consumption. ingested
     */
    public static KafkaEventDTO createConsumptionIngested(
            UUID recordId,
            UUID deviceId,
            UUID companyId,
            LocalDateTime timestamp,
            Double powerWatts,
            Double energyKwh,
            Double cpuPercent,
            Double memoryPercent,
            String status,
            List<ApplicationEventData> applications) {

        // Trouver l'application qui consomme le plus de CPU
        TopAppData topApp = null;
        if (applications != null && ! applications.isEmpty()) {
            ApplicationEventData top = applications.stream()
                    . filter(a -> a.getCpuPercent() != null)
                    .max((a, b) -> Double.compare(a.getCpuPercent(), b.getCpuPercent()))
                    .orElse(null);

            if (top != null) {
                topApp = TopAppData.builder()
                        .name(top.getName())
                        .cpuPercent(top.getCpuPercent())
                        .build();
            }
        }

        return KafkaEventDTO.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType("consumption. ingested")
                .timestamp(LocalDateTime.now())
                .data(ConsumptionEventData.builder()
                        .recordId(recordId.toString())
                        .deviceId(deviceId. toString())
                        .companyId(companyId.toString())
                        . timestamp(timestamp)
                        .powerWatts(powerWatts)
                        .energyKwh(energyKwh)
                        .cpuPercent(cpuPercent)
                        .memoryPercent(memoryPercent)
                        .status(status)
                        .applications(applications)
                        .topApp(topApp)
                        .build())
                .build();
    }
}