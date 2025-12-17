package com.nera.reporting.domain.model;

public enum ReportStatus {
    PENDING,      // En attente de génération
    GENERATING,   // En cours de génération
    COMPLETED,    // Terminé avec succès
    FAILED        // Échec de génération
}