package com.nera.ai.resource;

import com.nera.ai.dto.RecommendationResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/v1/ai/recommendations")
public class RecommendationResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public RecommendationResponse getRecommendations() {
        var r1 = new RecommendationResponse.Recommendation(
                "Switch to Firefox",
                "Chrome is consuming 25% more energy than Firefox on average.",
                1, 12.5
        );
        var r2 = new RecommendationResponse.Recommendation(
                "Disable Idle Slack",
                "Slack remains active in background for 52 users.",
                2, 5.2
        );

        return new RecommendationResponse(List.of(r1, r2));
    }
}