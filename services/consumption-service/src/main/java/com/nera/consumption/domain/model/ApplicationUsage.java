package com.nera.consumption.domain. model;

import io.quarkus. hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time. LocalDateTime;
import java.util. UUID;

/**
 * ENTITY: ApplicationUsage
 *
 * Représente l'utilisation d'UNE application pendant une mesure.
 * Chaque ConsumptionRecord peut avoir plusieurs ApplicationUsage.
 *
 * Exemple:  Si Chrome et VS Code sont ouverts, il y aura 2 ApplicationUsage.
 *
 * TABLE: application_usages
 */
@Entity
@Table(name = "application_usages")
public class ApplicationUsage extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType. UUID)
    public UUID id;

    /**
     * Lien vers l'enregistrement de consommation parent
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consumption_record_id", nullable = false)
    public ConsumptionRecord consumptionRecord;

    /**
     * ID du device (dénormalisé pour faciliter les requêtes)
     */
    @Column(name = "device_id", nullable = false)
    public UUID deviceId;

    /**
     * Nom de l'application (ex: "chrome", "code", "slack")
     */
    @Column(name = "app_name", nullable = false)
    public String appName;

    /**
     * Chemin de l'exécutable (ex: "C:\Program Files\Chrome\chrome.exe")
     */
    @Column(name = "app_path")
    public String appPath;

    /**
     * Catégorie de l'application (BROWSER, DEVELOPMENT, etc.)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "app_category")
    public ApplicationCategory appCategory;

    /**
     * ID du processus Windows/Linux
     */
    @Column(name = "process_id")
    public Integer processId;

    /**
     * Pourcentage CPU utilisé par cette application
     */
    @Column(name = "cpu_percent")
    public Double cpuPercent;

    /**
     * Mémoire utilisée par cette application en MB
     */
    @Column(name = "memory_mb")
    public Long memoryMb;

    /**
     * Estimation de la consommation électrique de cette app en Watts
     */
    @Column(name = "estimated_power_watts")
    public Double estimatedPowerWatts;

    /**
     * Nombre de fenêtres ouvertes
     */
    @Column(name = "window_count")
    public Integer windowCount;

    /**
     * Est-ce que l'application est au premier plan?
     */
    @Column(name = "is_foreground")
    public Boolean isForeground;

    /**
     * Durée d'utilisation en secondes
     */
    @Column(name = "duration_seconds")
    public Integer durationSeconds;

    /**
     * Date de création de l'enregistrement
     */
    @Column(name = "created_at")
    public LocalDateTime createdAt;

    public ApplicationUsage() {
        this.createdAt = LocalDateTime.now();
    }
}