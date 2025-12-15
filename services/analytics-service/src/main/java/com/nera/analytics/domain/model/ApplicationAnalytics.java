package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "app_analytics")
public class ApplicationAnalytics extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(nullable = false)
    public UUID companyId;

    @Column(nullable = false)
    public UUID deviceId;

    public String appName;
    public String appCategory;

    // Metrics énergétiques (Float dans ton diagramme, Double préféré en Java pour la précision)
    public Double totalEnergyKwh;
    public Double totalCpuHours;
    public Double avgPowerWatts;

    public Long totalUsageSeconds;
    public Integer sessionCount;

    public String period; // ex: "2025-12" ou "2025-W50"

    public LocalDateTime calculatedAt;
}