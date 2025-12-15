package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "app_rankings")
public class ApplicationRanking extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(nullable = false)
    public UUID companyId;

    public String appName;

    @Column(name = "ranking_position") // "rank" est un mot clé réservé en SQL, on renomme la colonne
    public Integer rank;

    public Double energyConsumptionKwh;
    public Double percentageOfTotal;

    public String trend; // "UP", "DOWN", "STABLE"
    public String period; // ex: "WEEK", "MONTH"
}