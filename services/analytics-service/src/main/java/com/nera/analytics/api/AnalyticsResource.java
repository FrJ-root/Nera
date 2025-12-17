package com.nera.analytics.api;

import com.nera.analytics.domain.model.EcoScore;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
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

    // Ce endpoint permet au Frontend d'afficher l'historique des scores d'un PC
    @GET
    @Path("/eco-score/device/{deviceId}")
    public List<EcoScore> getDeviceScores(@PathParam("deviceId") UUID deviceId) {
        // On utilise Panache pour chercher en base de données
        return EcoScore.list("deviceId = ?1 order by calculatedAt desc", deviceId);
    }

    @POST // ✅ NOUVELLE MÉTHODE DE DEBUG
    @Path("/debug/trigger-ranking")
    public Response triggerRanking() {
        rankingScheduler.calculateHourlyRanking();
        return Response.ok("Ranking calculation triggered! Check the logs and the 'app_rankings' table.").build();
    }
}