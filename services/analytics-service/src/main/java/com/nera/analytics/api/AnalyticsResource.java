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
     * @param period Période optionnelle au format "yyyy-MM" (ex: "2025-12")
     *               Si non fournie, utilise la période actuelle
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