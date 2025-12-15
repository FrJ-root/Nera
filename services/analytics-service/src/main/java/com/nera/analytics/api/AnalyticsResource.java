package com.nera.analytics.api;

import com.nera.analytics.domain.model.EcoScore;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.UUID;

@Path("/api/v1/analytics")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AnalyticsResource {

    // Ce endpoint permet au Frontend d'afficher l'historique des scores d'un PC
    @GET
    @Path("/eco-score/device/{deviceId}")
    public List<EcoScore> getDeviceScores(@PathParam("deviceId") UUID deviceId) {
        // On utilise Panache pour chercher en base de données
        return EcoScore.list("deviceId = ?1 order by calculatedAt desc", deviceId);
    }
}