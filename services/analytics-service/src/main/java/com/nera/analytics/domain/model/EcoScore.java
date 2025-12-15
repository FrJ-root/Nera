package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "eco_scores")
public class EcoScore extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(nullable = false)
    public UUID deviceId;

    public int score; // 0-100
    public String grade; // A, B, C, D, F

    // Détails du calcul (Breakdown)
    public int efficiencyScore;
    public int idleScore;
    public int peakScore;
    public int offHoursScore;

    public LocalDateTime calculatedAt;

    public EcoScore() {} // Constructeur vide obligatoire

    // Pour trouver facilement le dernier score d'un device
    public static EcoScore findLatestByDevice(UUID deviceId) {
        return find("deviceId = ?1 order by calculatedAt desc", deviceId).firstResult();
    }

    // Ajout par rapport au diagramme, stocké en String pour éviter la dépendance
    public String status; // Ex: "ONLINE", "IDLE"
}