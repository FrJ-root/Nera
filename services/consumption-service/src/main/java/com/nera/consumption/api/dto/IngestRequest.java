package com.nera.consumption.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok. Data;
import lombok.NoArgsConstructor;
import java.time. LocalDateTime;
import java.util. List;

/**
 * DTO:  IngestRequest
 *
 * Représente les données envoyées par l'Agent Shell à POST /ingest
 *
 * Exemple de JSON reçu:
 * {
 *   "deviceId": "uuid-123",
 *   "timestamp": "2025-12-15T16:00:00",
 *   "cpu":  { "usagePercent": 45.5 },
 *   "memory": { "usagePercent":  62.0, "totalMB": 16384, "usedMB": 10035 },
 *   "power": { "estimatedWatts":  55.5 },
 *   "applications": [
 *     { "name": "Code", "category": "DEVELOPMENT", "cpuPercent": 15.2, ...  },
 *     { "name": "Chrome", "category": "BROWSER", "cpuPercent": 12.8, ... }
 *   ]
 * }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IngestRequest {

    /**
     * ID du device qui envoie les données
     */
    private String deviceId;

    /**
     * Timestamp de la mesure
     */
    private LocalDateTime timestamp;

    /**
     * Données CPU
     */
    private CpuData cpu;

    /**
     * Données mémoire
     */
    private MemoryData memory;

    /**
     * Données de consommation électrique
     */
    private PowerData power;

    /**
     * Liste des applications actives
     */
    private List<ApplicationData> applications;

    /**
     * Données CPU
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CpuData {
        private Double usagePercent;
    }

    /**
     * Données mémoire
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MemoryData {
        private Double usagePercent;
        private Long totalMB;
        private Long usedMB;
    }

    /**
     * Données de consommation électrique
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PowerData {
        private Double estimatedWatts;
    }

    /**
     * Données d'une application
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApplicationData {
        private String appUsageId;
        private String name;
        private String category;
        private Double cpuPercent;
        private Long memoryMb;
        private Double estimatedPowerWatts;
        private Boolean isForeground;
        private Long durationSeconds;
    }
}