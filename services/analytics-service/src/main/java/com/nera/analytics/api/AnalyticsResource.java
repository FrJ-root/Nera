package com.nera.analytics.api;

import com.nera.analytics.domain.model.ApplicationAnalytics;
import com.nera.analytics.domain.model.CarbonFootprint;
import com.nera.analytics.domain.model.EcoScore;
import com.nera.analytics.domain.service.CarbonCalculator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import com.nera.analytics.infrastructure.scheduler.RankingScheduler;
import com.nera.analytics.domain.model.ApplicationRanking;
import com.nera.analytics.domain.model.Anomaly;
import com.nera.analytics.domain.model.GamificationProfile;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/analytics")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AnalyticsResource {

    @Inject // ✅ NOUVEAU
    RankingScheduler rankingScheduler;

    @Inject
    CarbonCalculator carbonCalculator;

    // Ce endpoint permet au Frontend d'afficher l'historique des scores d'un PC
    @GET
    @Path("/eco-score/device/{deviceId}")
    public List<EcoScore> getDeviceScores(@PathParam("deviceId") UUID deviceId) {
        // On utilise Panache pour chercher en base de données
        return EcoScore.list("deviceId = ?1 order by calculatedAt desc", deviceId);
    }

    /**
     * Endpoint pour obtenir le carbon footprint d'une company
     * Selon le contrat: GET /api/v1/analytics/carbon/company
     * 
     * @param companyId L'ID de la company (pour l'instant en query param,
     *                  à adapter avec JWT si nécessaire)
     * @param period    Période optionnelle au format "yyyy-MM" (ex: "2025-12")
     *                  Si non fournie, utilise la période actuelle
     */
    @GET
    @Path("/carbon/company")
    public CarbonFootprintResponse getCarbonFootprint(
            @QueryParam("companyId") UUID companyId,
            @QueryParam("period") String period) {

        if (companyId == null) {
            throw new BadRequestException("companyId is required");
        }

        // Si pas de période spécifiée, utiliser la période actuelle
        if (period == null || period.isEmpty()) {
            period = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        }

        // Calculer ou récupérer le carbon footprint pour cette période
        CarbonFootprint footprint = carbonCalculator.calculateForCompanyAndPeriod(companyId, period);

        // Calculer la variation par rapport au mois précédent
        String vsLastMonth = carbonCalculator.calculateVsLastMonth(companyId, period);

        // Construire la réponse selon le contrat
        CarbonFootprintResponse response = new CarbonFootprintResponse();
        response.totalKgCO2 = footprint.totalKgCO2;
        response.totalKwh = footprint.totalEnergyKwh;
        response.period = footprint.period;
        response.vsLastMonth = vsLastMonth != null ? vsLastMonth : "N/A";

        return response;
    }

    @POST // ✅ NOUVELLE MÉTHODE DE DEBUG
    @Path("/debug/trigger-ranking")
    public Response triggerRanking() {
        try {
            rankingScheduler.calculateHourlyRanking();
            DebugResponse response = new DebugResponse();
            response.message = "Ranking calculation triggered successfully";
            response.status = "success";
            response.timestamp = LocalDateTime.now().toString();
            return Response.ok(response).build();
        } catch (Exception e) {
            DebugResponse response = new DebugResponse();
            response.message = "Error triggering ranking: " + e.getMessage();
            response.status = "error";
            response.timestamp = LocalDateTime.now().toString();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(response).build();
        }
    }

    @GET
    @Path("/ranking")
    public List<ApplicationRanking> getRanking(@QueryParam("companyId") UUID companyId) {
        if (companyId != null) {
            return ApplicationRanking.list("companyId", companyId);
        }
        return ApplicationRanking.listAll();
    }

    @GET
    @Path("/anomalies")
    public List<Anomaly> getAnomalies(@QueryParam("companyId") UUID companyId) {
        if (companyId != null) {
            return Anomaly.list("companyId order by detectedAt desc", companyId);
        }
        return Anomaly.list("order by detectedAt desc");
    }

    @GET
    @Path("/stats/repartition")
    public RepartitionResponse getRepartition(@QueryParam("companyId") UUID companyId) {
        if (companyId == null) {
            throw new BadRequestException("companyId is required");
        }

        RepartitionResponse res = new RepartitionResponse();

        // 1. By Department (Using App Category as proxy)
        java.util.List<Object[]> categoryAggr = ApplicationAnalytics.getEntityManager()
                .createQuery(
                        "SELECT a.appCategory, SUM(a.totalEnergyKwh) FROM ApplicationAnalytics a WHERE a.companyId = ?1 GROUP BY a.appCategory",
                        Object[].class)
                .setParameter(1, companyId)
                .getResultList();

        res.byDepartment = categoryAggr.stream()
                .map(row -> new RepartitionItem((String) row[0], (Double) row[1]))
                .collect(java.util.stream.Collectors.toList());

        // 2. By Profile (Simplified grouping by device type from analytics records)
        // Note: Real "Profile" would come from consumption-service, but we can
        // aggregate
        // local data.
        java.util.List<Object[]> profileAggr = ApplicationAnalytics.getEntityManager()
                .createQuery(
                        "SELECT a.appCategory, COUNT(DISTINCT a.deviceId) FROM ApplicationAnalytics a WHERE a.companyId = ?1 GROUP BY a.appCategory",
                        Object[].class)
                .setParameter(1, companyId)
                .getResultList();

        res.byProfile = profileAggr.stream()
                .map(row -> new RepartitionItem((String) row[0], ((Long) row[1]).doubleValue()))
                .collect(java.util.stream.Collectors.toList());

        // Fallback for empty data to avoid blank UI during dev
        if (res.byDepartment.isEmpty()) {
            res.byDepartment = java.util.List.of(new RepartitionItem("Aucune donnée", 0.0));
            res.byProfile = java.util.List.of(new RepartitionItem("Aucune donnée", 0.0));
        }

        return res;
    }

    @GET
    @Path("/quests/device/{deviceId}")
    public java.util.List<QuestResponse> getQuests(@PathParam("deviceId") UUID deviceId) {
        GamificationProfile profile = GamificationProfile.findByDeviceId(deviceId);

        // Define standard quests
        QuestResponse q1 = new QuestResponse("Chasseur de Fantômes", "Réduisez votre consommation idle de 10%", 50, 0);
        QuestResponse q2 = new QuestResponse("Guerrier du Weekend", "Éteignez votre PC avant le weekend", 100, 0);
        QuestResponse q3 = new QuestResponse("Eco-Maître", "Maintenez un score > 80 pendant 5 jours", 150, 0);

        if (profile != null && profile.questState != null) {
            // Very simple parsing of the mock JSON string "{"ghost_hunter": true, ...}"
            if (profile.questState.contains("\"ghost_hunter\": true"))
                q1.progress = 100;
            if (profile.questState.contains("\"weekend_warrior\": true"))
                q2.progress = 100;
            // progress could be more dynamic in a real implementation
        }

        return java.util.List.of(q1, q2, q3);
    }

    public static class RepartitionResponse {
        public List<RepartitionItem> byDepartment;
        public List<RepartitionItem> byProfile;
    }

    public static class RepartitionItem {
        public String label;
        public Double value;

        public RepartitionItem(String label, Double value) {
            this.label = label;
            this.value = value;
        }
    }

    public static class QuestResponse {
        public String title;
        public String description;
        public Integer reward;
        public Integer progress;

        public QuestResponse(String title, String description, Integer reward, Integer progress) {
            this.title = title;
            this.description = description;
            this.reward = reward;
            this.progress = progress;
        }
    }

    public static class RecommendationResponse {
        public Double totalKgCO2;
        public Double totalKwh;
        public String period;
        public String vsLastMonth;
    }

    @GET
    @Path("/gamification/device/{deviceId}")
    public Response getGamificationProfile(@PathParam("deviceId") UUID deviceId) {
        GamificationProfile profile = GamificationProfile.findByDeviceId(deviceId);
        if (profile == null) {
            // Create a default empty profile if none exists
            profile = new GamificationProfile();
            profile.deviceId = deviceId;
            profile.persist();
        }
        return Response.ok(profile).build();
    }

    // DTO pour la réponse du carbon footprint
    public static class CarbonFootprintResponse {
        public Double totalKgCO2;
        public Double totalKwh;
        public String period;
        public String vsLastMonth;
    }

    // DTO pour la réponse de debug
    public static class DebugResponse {
        public String message;
        public String status;
        public String timestamp;
    }
}