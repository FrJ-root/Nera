package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.model.GamificationProfile;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.UUID;

@ApplicationScoped
public class GamificationService {

    private static final int XP_PER_GREEN_DAY = 50;
    private static final int COINS_PER_GREEN_DAY = 10;
    private static final int BONUS_QUEST_GHOST_HUNTER = 20; // XP + Coins

    @Transactional
    public void processDailyScore(UUID deviceId, EcoScore dailyScore) {
        GamificationProfile profile = GamificationProfile.findByDeviceId(deviceId);
        if (profile == null) {
            profile = new GamificationProfile();
            profile.deviceId = deviceId;
            profile.persist();
        }

        // Avoid processing the same day twice
        if (LocalDate.now().equals(profile.lastUpdated)) {
            return;
        }

        // 1. Base Rewards for Good Score (Grade A or B, > 75)
        if (dailyScore.score >= 75) {
            profile.addXp(XP_PER_GREEN_DAY);
            profile.coinsBalance += COINS_PER_GREEN_DAY;
        }

        // 2. Quest: "The Ghost Hunter" (Good Idle Score)
        // If idleScore is maxed (meaning low idle consumption), grant bonus
        if (dailyScore.idleScore >= 25) { // Assuming 25 is max for idle
            profile.addXp(BONUS_QUEST_GHOST_HUNTER);
            profile.coinsBalance += BONUS_QUEST_GHOST_HUNTER;
        }

        // 3. Mark as updated
        profile.lastUpdated = LocalDate.now();
        profile.persist(); // Panache method

        // "WARNING: HIGH CONSUMPTION DETECTED. RAID STARTED!"
        System.out.println("👾 RAID STARTED: REDUCE CONSUMPTION NOW!");
    }

    /**
     * 🔮 The Eco-Oracle
     * Predicts potential XP gain for tomorrow and gives a tip.
     */
    public String getOraclePrediction(int currentStreak, double averageConsumption) {
        if (currentStreak > 3) {
            return "🔥 You are on fire! Maintain this consumption (" + averageConsumption + "W) to hit Level "
                    + (currentStreak / 10 + 1) + " soon.";
        } else {
            return "🔮 The Oracle sees potential. If you lower idle power by 10%, you will earn a 'Ghost Hunter' bonus tomorrow.";
        }
    }
}
