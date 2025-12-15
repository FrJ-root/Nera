package com.nera.alerting.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import com.nera.alerting.model.enums.AlertSeverity;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "alert_rules")
public class AlertRule extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "company_id", nullable = false)
    public UUID companyId;

    public String name;

    @Column(name = "target_app")
    public String targetApp;

    @Column(name = "condition_metric")
    public String conditionMetric;

    @Column(name = "condition_operator")
    public String conditionOperator;

    @Column(name = "condition_value")
    public Float conditionValue;

    @Enumerated(EnumType.STRING)
    public AlertSeverity severity;

    public Boolean enabled;

    public boolean evaluate(Float metricValue) {
        if (!enabled) return false;

        return switch (conditionOperator) {
            case ">" -> metricValue > conditionValue;
            case "<" -> metricValue < conditionValue;
            case ">=" -> metricValue >= conditionValue;
            case "<=" -> metricValue <= conditionValue;
            case "==" -> Math.abs(metricValue - conditionValue) < 0.001;
            default -> false;
        };
    }
}