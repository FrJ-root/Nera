package com.nera.ai.resource;

import com.nera.ai.dto.DailyInsightResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/v1/ai/insights/daily")
public class DailyInsightResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public DailyInsightResponse getDailyInsights() {
        return new DailyInsightResponse(
                "Positive day! Eco-Score increased by +3%.",
                List.of(
                        new DailyInsightResponse.Highlight("POSITIVE", "Tech department reduced consumption by 8%."),
                        new DailyInsightResponse.Highlight("NEGATIVE", "Marketing floor devices were left on overnight.")
                )
        );
    }
}