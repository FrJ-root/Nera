package com.nera.analytics.infrastructure.scheduler;

import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.domain.model.ApplicationRanking;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@ApplicationScoped
public class RankingScheduler {

    private static final Logger LOG = Logger.getLogger(RankingScheduler.class);

    // Se lance toutes les heures à H:00:00
    // Pour tester, tu peux changer en : @Scheduled(every = "30s")
    @Scheduled(cron = "0 0 * * * ?")
    @Transactional
    public void calculateHourlyRanking() {
        LOG.info("🏆 Lancement du calcul du classement des applications...");

        String currentPeriod = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        String rankingPeriod = "HOURLY"; // On pourrait avoir des classements WEEKLY, MONTHLY...

        // 1. On supprime l'ancien classement pour le recalculer à neuf
        ApplicationRanking.delete("period", rankingPeriod);

        // 2. On agrège les données par nom d'application pour toute la compagnie
        // NOTE: C'est une requête complexe. Panache nous aide.
        // On groupe par 'appName' et on somme 'totalEnergyKwh'
        List<ApplicationRankingView> topApps = ApplicationAnalytics.find(
                "select appName as name, sum(totalEnergyKwh) as totalEnergy " +
                        "from ApplicationAnalytics where period = ?1 " +
                        "group by appName order by totalEnergy desc", currentPeriod
        ).project(ApplicationRankingView.class).page(0, 10).list();

        // 3. On crée les nouveaux enregistrements de classement
        int rank = 1;
        for (ApplicationRankingView app : topApps) {
            ApplicationRanking rankingEntry = new ApplicationRanking();
            // On a besoin de companyId, on le prend du premier enregistrement trouvé
            // C'est une simplification, en vrai on devrait grouper par companyId aussi
            ApplicationAnalytics.<ApplicationAnalytics>find("appName", app.name).firstResultOptional().ifPresent(a -> rankingEntry.companyId = a.companyId);

            rankingEntry.appName = app.name;
            rankingEntry.rank = rank++;
            rankingEntry.energyConsumptionKwh = app.totalEnergy;
            rankingEntry.period = rankingPeriod;
            rankingEntry.persist();
        }

        LOG.infof("🏆 Classement terminé. %d applications classées.", topApps.size());
    }

    // Une classe "DTO" pour projeter le résultat de notre requête d'agrégation
    public static class ApplicationRankingView {
        public String name;
        public Double totalEnergy;
    }
}