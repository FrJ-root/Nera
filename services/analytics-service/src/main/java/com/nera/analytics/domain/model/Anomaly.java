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

    public String appName;

    @Enumerated(EnumType.STRING)
    public AnomalyType type;

    @Enumerated(EnumType.STRING)
    public AnomalySeverity severity;

    public Double currentValue;
    public Double expectedValue;

    public LocalDateTime detectedAt;

    public enum AnomalyType {
        OVERCONSUMPTION, APP_HIGH_USAGE, IDLE_TOO_LONG, NIGHT_ACTIVITY
    }

    public enum AnomalySeverity {
        CRITICAL, WARNING, INFO
    }
}