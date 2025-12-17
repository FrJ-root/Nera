package com. nera.consumption. domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java. time.LocalDateTime;
import java.util. ArrayList;
import java. util.List;
import java.util. UUID;

/**
 * ENTITY:  ConsumptionRecord
 *
 * Représente UN enregistrement de consommation envoyé par l'Agent.
 * L'Agent envoie des données toutes les 30 secondes.
 * Chaque envoi crée un ConsumptionRecord.
 *
 * TABLE: consumption_records
 */
@Entity
@Table(name = "consumption_records")
public class ConsumptionRecord extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    /**
     * ID du device qui a envoyé les données
     */
    @Column(name = "device_id", nullable = false)
    public UUID deviceId;

    /**
     * Timestamp de la mesure (quand les données ont été collectées)
     */
    @Column(name = "timestamp", nullable = false)
    public LocalDateTime timestamp;

    /**
     * Consommation en Watts au moment de la mesure
     */
    @Column(name = "power_watts")
    public Double powerWatts;

    /**
     * Énergie consommée en kWh (calculée)
     * Formule: (powerWatts * duréeEnHeures) / 1000
     */
    @Column(name = "energy_kwh")
    public Double energyKwh;

    /**
     * Pourcentage d'utilisation CPU (0-100)
     */
    @Column(name = "cpu_percent")
    public Double cpuPercent;

    /**
     * Pourcentage d'utilisation mémoire (0-100)
     */
    @Column(name = "memory_percent")
    public Double memoryPercent;

    /**
     * Statut de l'enregistrement (ACTIVE, PROCESSED, ARCHIVED)
     */
    @Column(name = "status")
    public String status;

    /**
     * Liste des applications actives pendant cette mesure
     * Relation One-To-Many avec ApplicationUsage
     */
    @OneToMany(mappedBy = "consumptionRecord", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<ApplicationUsage> applications = new ArrayList<>();

    /**
     * Date de création de l'enregistrement
     */
    @Column(name = "created_at")
    public LocalDateTime createdAt;

    public ConsumptionRecord() {
        this.createdAt = LocalDateTime.now();
        this.status = "ACTIVE";
    }

    /**
     * Ajoute une application à cet enregistrement
     * Gère automatiquement la relation bidirectionnelle
     */
    public void addApplication(ApplicationUsage app) {
        applications.add(app);
        app.consumptionRecord = this;
    }
}