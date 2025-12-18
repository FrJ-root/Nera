package com.nera.analytics.infrastructure.scheduler;

import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.service.GamificationService;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class GamificationScheduler {

    private static final Logger LOG = Logger.getLogger(GamificationScheduler.class);

    @Inject
    GamificationService gamificationService;

    // Runs every day at 1 AM
    @Scheduled(cron = "0 0 1 * * ?")
    @Transactional
    public void processDailyGamification() {
        LOG.info("🛡️ Starting Daily Gamification Update (RPG)...");

        // 1. Find all distinct devices that have at least one score
        // This is a simplification. In a real app we'd have a Device registry.
        // Here we query distinct deviceIds from EcoScore table.
        // Note: Panache/HQL required.
        // Fix: Use a custom HQL query to get only the deviceIds as a List<UUID>
        List<UUID> deviceIds = EcoScore.getEntityManager()
                .createQuery("SELECT DISTINCT e.deviceId FROM EcoScore e", UUID.class)
                .getResultList();

        for (UUID deviceId : deviceIds) {
            // 2. Get the latest score for this device
            // Ideally we should get the average of "Yesterday", but for MVP we take the
            // latest.
            EcoScore latestScore = EcoScore.findLatestByDevice(deviceId);

            if (latestScore != null) {
                try {
                    gamificationService.processDailyScore(deviceId, latestScore);
                } catch (Exception e) {
                    LOG.errorf("Error processing gamification for device %s: %s", deviceId, e.getMessage());
                }
            }
        }

        LOG.info("🛡️ Daily Gamification Update Complete.");
    }
}
