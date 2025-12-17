package com.nera.analytics.infrastructure.scheduler;

import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.domain.service.CarbonCalculator;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * Scheduler pour pré-calculer le carbon footprint périodiquement
 * Se lance toutes les heures pour mettre à jour le carbon footprint du mois en cours
 */
@ApplicationScoped
public class CarbonFootprintScheduler {

    private static final Logger LOG = Logger.getLogger(CarbonFootprintScheduler.class);

    @jakarta.inject.Inject
    CarbonCalculator carbonCalculator;

    /**
     * Calcule le carbon footprint pour toutes les companies ayant des données
     * Se lance toutes les heures à H:15:00 (après le ranking scheduler)
     */
    @Scheduled(cron = "0 15 * * * ?")
    @Transactional
    public void calculateCarbonFootprints() {
        LOG.info("🌍 Lancement du calcul du carbon footprint pour toutes les companies...");

        String currentPeriod = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));

        // Récupérer toutes les companies distinctes qui ont des données d'application analytics
        List<UUID> companyIds = ApplicationAnalytics
                .find("select distinct companyId from ApplicationAnalytics where period = ?1", currentPeriod)
                .project(UUID.class)
                .list();

        int calculatedCount = 0;
        for (UUID companyId : companyIds) {
            try {
                carbonCalculator.calculateForCompanyAndPeriod(companyId, currentPeriod);
                calculatedCount++;
            } catch (Exception e) {
                LOG.errorf(e, "❌ Erreur lors du calcul du carbon footprint pour company %s", companyId);
            }
        }

        LOG.infof("✅ Carbon footprint calculé pour %d company(s).", calculatedCount);
    }
}

