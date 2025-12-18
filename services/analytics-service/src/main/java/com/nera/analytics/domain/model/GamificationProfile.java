package com.nera.analytics.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "gamification_profiles")
public class GamificationProfile extends PanacheEntityBase {

    @Id
    public UUID deviceId;

    @Column(nullable = false)
    public int level = 1;

    @Column(nullable = false)
    public int xp = 0;

    @Column(nullable = false)
    public int coinsBalance = 0;

    // JSON string storing daily quest states e.g. {"ghost_hunter": true,
    // "weekend_warrior": false}
    // In a real app we might use a separate table or a proper JSONB type
    @Column(columnDefinition = "TEXT")
    public String questState = "{}";

    public LocalDate lastUpdated;

    public void addXp(int amount) {
        this.xp += amount;
        // Simple leveling curve: Level * 100 XP required for next level
        int xpRequired = this.level * 100;
        if (this.xp >= xpRequired) {
            this.level++;
            this.xp -= xpRequired; // Carry over excess XP
        }
    }

    public static GamificationProfile findByDeviceId(UUID deviceId) {
        return find("deviceId", deviceId).firstResult();
    }
}
