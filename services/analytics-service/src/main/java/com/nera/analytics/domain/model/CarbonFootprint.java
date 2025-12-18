package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "carbon_footprints")
public class CarbonFootprint extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(nullable = false)
    public UUID companyId;

    @Column(nullable = false)
    public String period; // Format: "yyyy-MM" (ex: "2025-12")

    // Données énergétiques
    @Column(nullable = false)
    public Double totalEnergyKwh;

    // Données de carbon footprint
    @Column(nullable = false)
    public Double totalKgCO2;

    @Column(nullable = false)
    public LocalDateTime calculatedAt;

    public CarbonFootprint() {}

    // Trouver le carbon footprint pour une company et une période donnée
    public static CarbonFootprint findByCompanyAndPeriod(UUID companyId, String period) {
        return find("companyId = ?1 and period = ?2", companyId, period).firstResult();
    }

    // Trouver tous les carbon footprints d'une company
    public static java.util.List<CarbonFootprint> findByCompany(UUID companyId) {
        return list("companyId = ?1 order by period desc", companyId);
    }
}

