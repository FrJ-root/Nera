package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.model.GamificationProfile;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class GamificationServiceTest {

    @Inject
    GamificationService gamificationService;

    @Test
    @Transactional
    public void testLevelUpAndRewards() {
        UUID deviceId = UUID.randomUUID();

        // Mock a "Green" Score
        EcoScore score = new EcoScore();
        score.deviceId = deviceId;
        score.score = 80; // Grade B
        score.idleScore = 25; // Perfect Idle (Ghost Hunter Quest)

        // Process
        gamificationService.processDailyScore(deviceId, score);

        // Verify Profile created
        GamificationProfile profile = GamificationProfile.findByDeviceId(deviceId);
        assertNotNull(profile);
        assertEquals(1, profile.level);
        // XP: 50 (Green Day) + 20 (Ghost Hunter) = 70
        assertEquals(70, profile.xp);
        // Coins: 10 (Green Day) + 20 (Ghost Hunter) = 30
        assertEquals(30, profile.coinsBalance);

        // Process another day to trigger Level Up (Need 100 XP for Level 2)
        // Simulate next day by nuking the lastUpdated check (or we could just not set
        // it in the first place if we had more control, but here we just accept the
        // logic)
        profile.lastUpdated = java.time.LocalDate.now().minusDays(1);
        profile.persist();

        gamificationService.processDailyScore(deviceId, score); // +70 XP again -> Total 140. Level 1 needs 100.

        // Refresh
        profile = GamificationProfile.findByDeviceId(deviceId);
        assertEquals(2, profile.level);
        assertEquals(40, profile.xp); // 140 - 100 = 40
    }
}
