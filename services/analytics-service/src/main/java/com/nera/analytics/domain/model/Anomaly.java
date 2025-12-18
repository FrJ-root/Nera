package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "anomalies")
public class Anomaly extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(nullable = false)
    public UUID deviceId;

    public UUID companyId;

    public String appName;

    public String category;

    // On utilise les Enums externes
    // STRING est important pour lire "CRITICAL" dans la BDD au lieu de "0"
    @Enumerated(EnumType.STRING)
    public AnomalyType type;

    @Enumerated(EnumType.STRING)
    public AnomalySeverity severity;

    public Double currentValue;
    public Double expectedValue;

    // Z-score MAD fields
    public Double zScore;
    public Double deviationPercent;
    public String period;

    public LocalDateTime detectedAt;
}