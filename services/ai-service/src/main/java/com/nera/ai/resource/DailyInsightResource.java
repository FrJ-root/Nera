package com.nera.ai.resource;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.ai.dto.DailyInsightResponse;
import com.nera.ai.service.AiAssistant;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.jboss.logging.Logger;

@Path("/api/v1/ai/insights/daily")
public class DailyInsightResource {

    private static final Logger LOG = Logger.getLogger(DailyInsightResource.class);

    @Inject
    AiAssistant aiAssistant;

    @Inject
    ObjectMapper objectMapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public DailyInsightResponse getDailyInsights() {
        LOG.info("🤖 Requesting dynamic daily insights from AI...");
        try {
            String json = aiAssistant.generateDailyInsights();
            return objectMapper.readValue(json, DailyInsightResponse.class);
        } catch (Exception e) {
            LOG.error("Failed to generate daily insights with AI", e);
            // Fallback to basic data
            return new DailyInsightResponse("No insights available today.", List.of());
        }
    }
}