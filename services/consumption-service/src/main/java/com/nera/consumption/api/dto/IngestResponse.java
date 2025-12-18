package com.nera.consumption.api. dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO: IngestResponse
 *
 * Réponse envoyée à l'Agent Shell après POST /ingest
 *
 * Exemple de JSON envoyé:
 * {
 *   "status": "accepted",
 *   "recordId": "uuid-record-123",
 *   "energyKwh":  0.045,
 *   "applicationsCount": 5,
 *   "message": "Consumption data recorded successfully"
 * }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IngestResponse {

    /**
     * Statut de la requête:  "accepted" ou "error"
     */
    private String status;

    /**
     * ID de l'enregistrement créé
     */
    private String recordId;

    /**
     * Énergie calculée en kWh
     */
    private Double energyKwh;

    /**
     * Nombre d'applications enregistrées
     */
    private Integer applicationsCount;

    /**
     * Message descriptif
     */
    private String message;

    /**
     * Factory method pour créer une réponse de succès
     */
    public static IngestResponse accepted(String recordId, Double energyKwh, int appsCount) {
        return IngestResponse.builder()
                .status("accepted")
                .recordId(recordId)
                .energyKwh(energyKwh)
                .applicationsCount(appsCount)
                .message("Consumption data recorded successfully")
                .build();
    }

    /**
     * Factory method pour créer une réponse d'erreur
     */
    public static IngestResponse error(String message) {
        return IngestResponse.builder()
                .status("error")
                .message(message)
                .build();
    }
}