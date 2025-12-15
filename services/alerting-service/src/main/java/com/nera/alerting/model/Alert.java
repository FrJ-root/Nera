package com.nera.alerting.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import org.hibernate.annotations.CreationTimestamp;
import com.nera.alerting.model.enums.AlertSeverity;
import com.nera.alerting.model.enums.AlertStatus;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "alerts")
public class Alert extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "device_id")
    public UUID deviceId;

    @Column(name = "app_name")
    public String appName;

    @Enumerated(EnumType.STRING)
    public AlertSeverity severity;

    @Enumerated(EnumType.STRING)
    public AlertStatus status;

    public String title;

    @Column(columnDefinition = "TEXT")
    public String message;

    @CreationTimestamp
    @Column(name = "triggered_at")
    public LocalDateTime triggeredAt;

    @Column(name = "resolved_at")
    public LocalDateTime resolvedAt;

    public void acknowledge() {
        this.status = AlertStatus.ACKNOWLEDGED;
    }

    public void resolve() {
        this.status = AlertStatus.RESOLVED;
        this.resolvedAt = LocalDateTime.now();
    }
}