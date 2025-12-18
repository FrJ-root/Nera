package com.nera.analytics.domain.service;

import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.domain.model.CarbonFootprint;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@ApplicationScoped
public class CarbonCalculator {

    private static final Logger LOG = Logger.getLogger(CarbonCalculator.class);
    
    // Facteur de conversion CO2 pour l'électricité (kg CO2/kWh)
    // Valeur par défaut pour le Maroc (mix énergétique avec énergies renouvelables)
    // Configurable via application.properties: analytics.carbon.co2-emission-factor
    @Inject
    @ConfigProperty(name = "analytics.carbon.co2-emission-factor", defaultValue = "0.42")
    double co2EmissionFactor;

    /**
     * Calcule le carbon footprint pour une company sur une période donnée
     * en agrégeant toutes les consommations énergétiques des applications
     */
    @Transactional
    public CarbonFootprint calculateForCompanyAndPeriod(UUID companyId, String period) {
        LOG.infof("🌍 Calcul du carbon footprint pour company %s, période %s", companyId, period);

        // Agrégation de toutes les consommations énergétiques pour cette company et cette période
        Double totalEnergyKwh = ApplicationAnalytics
                .find("select sum(totalEnergyKwh) from ApplicationAnalytics where companyId = ?1 and period = ?2", 
                       companyId, period)
                .project(Double.class)
                .firstResult();

        // Si aucune donnée, on retourne 0
        if (totalEnergyKwh == null || totalEnergyKwh == 0) {
            totalEnergyKwh = 0.0;
        }

        // Calcul du CO2: Energie (kWh) * Facteur de conversion (kg CO2/kWh)
        Double totalKgCO2 = totalEnergyKwh * co2EmissionFactor;
        
        LOG.infof("🌍 Facteur de conversion utilisé: %.4f kg CO2/kWh (Maroc)", co2EmissionFactor);

        // Chercher si un enregistrement existe déjà pour cette company et période
        CarbonFootprint footprint = CarbonFootprint.findByCompanyAndPeriod(companyId, period);
        
        if (footprint == null) {
            footprint = new CarbonFootprint();
            footprint.companyId = companyId;
            footprint.period = period;
        }

        footprint.totalEnergyKwh = totalEnergyKwh;
        footprint.totalKgCO2 = totalKgCO2;
        footprint.calculatedAt = LocalDateTime.now();

        footprint.persist();
        LOG.infof("✅ Carbon footprint calculé: %.2f kWh → %.2f kg CO2", totalEnergyKwh, totalKgCO2);

        return footprint;
    }

    /**
     * Calcule le carbon footprint pour la période actuelle (mois en cours)
     */
    @Transactional
    public CarbonFootprint calculateForCurrentPeriod(UUID companyId) {
        String currentPeriod = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        return calculateForCompanyAndPeriod(companyId, currentPeriod);
    }

    /**
     * Calcule le pourcentage de variation par rapport au mois précédent
     * Retourne null si pas de données pour le mois précédent
     * 
     * Note: Le currentFootprint doit déjà être calculé avant d'appeler cette méthode
     */
    public String calculateVsLastMonth(UUID companyId, String currentPeriod) {
        // Extraire l'année et le mois de la période actuelle
        String[] parts = currentPeriod.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);

        // Calculer le mois précédent
        int previousMonth = month - 1;
        int previousYear = year;
        if (previousMonth < 1) {
            previousMonth = 12;
            previousYear--;
        }

        String previousPeriod = String.format("%04d-%02d", previousYear, previousMonth);

        CarbonFootprint currentFootprint = CarbonFootprint.findByCompanyAndPeriod(companyId, currentPeriod);
        CarbonFootprint previousFootprint = CarbonFootprint.findByCompanyAndPeriod(companyId, previousPeriod);

        // Si pas de données pour la période actuelle ou précédente, pas de comparaison possible
        if (currentFootprint == null || previousFootprint == null) {
            return null;
        }

        // Si le mois précédent avait 0 CO2, on ne peut pas calculer de pourcentage
        if (previousFootprint.totalKgCO2 == null || previousFootprint.totalKgCO2 == 0) {
            return null;
        }

        double variation = ((currentFootprint.totalKgCO2 - previousFootprint.totalKgCO2) / previousFootprint.totalKgCO2) * 100;
        
        // Formater avec le signe + ou -
        String sign = variation >= 0 ? "+" : "";
        return String.format("%s%.1f%%", sign, variation);
    }
}

