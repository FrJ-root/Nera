package com. nera.consumption. domain.model;

import io.quarkus.hibernate.orm. panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.UUID;

/**
 * ENTITY: JobProfile
 *
 * Définit un profil de travail avec des valeurs de référence
 * pour la consommation énergétique attendue.
 *
 * Exemples de profils:
 * - "Développeur" : CPU moyen, RAM élevée
 * - "Designer" : CPU élevé, RAM très élevée
 * - "Administratif" : CPU faible, RAM faible
 *
 * TABLE:  job_profiles
 */
@Entity
@Table(name = "job_profiles")
public class JobProfile extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    /**
     * Nom du profil (ex:  "Développeur", "Designer", "Manager")
     */
    @Column(name = "name", nullable = false)
    public String name;

    /**
     * Consommation de référence en Watts
     */
    @Column(name = "baseline_power_watts")
    public Double baselinePowerWatts;

    /**
     * Consommation journalière attendue en kWh
     */
    @Column(name = "expected_daily_kwh")
    public Double expectedDailyKwh;

    public JobProfile() {}
}