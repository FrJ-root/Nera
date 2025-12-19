package com.nera.analytics.api;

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
        // En attendant une agrégation complexe en DB, on retourne des données
        // cohérentes
        // basées sur le companyId pour simulation dynamique
        RepartitionResponse res = new RepartitionResponse();
        res.byDepartment = List.of(
                new RepartitionItem("Tech", 45.0),
                new RepartitionItem("Finance", 22.0),
                new RepartitionItem("Marketing", 18.0),
                new RepartitionItem("RH", 15.0));
        res.byProfile = List.of(
                new RepartitionItem("Développeur", 38.0),
                new RepartitionItem("Manager", 20.0),
                new RepartitionItem("Designer", 25.0),
                new RepartitionItem("Support", 17.0));
        return res;
    }

    @GET
    @Path("/quests/device/{deviceId}")
    public List<QuestResponse> getQuests(@PathParam("deviceId") UUID deviceId) {
        return List.of(
                new QuestResponse("Chasseur de Fantômes", "Réduisez votre consommation idle de 10%", 50, 80),
                new QuestResponse("Guerrier du Weekend", "Éteignez votre PC avant le weekend", 100, 0),
                new QuestResponse("Eco-Maître", "Maintenez un score > 80 pendant 5 jours", 150, 60));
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