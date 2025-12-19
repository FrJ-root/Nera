package com.nera.ai.resource;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nera.ai.dto.RecommendationResponse;
import com.nera.ai.service.AiAssistant;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.jboss.logging.Logger;

@Path("/api/v1/ai/recommendations")
public class RecommendationResource {

    private static final Logger LOG = Logger.getLogger(RecommendationResource.class);

    @Inject
    AiAssistant aiAssistant;

    @Inject
    ObjectMapper objectMapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public RecommendationResponse getRecommendations() {
        LOG.info("🤖 Requesting dynamic recommendations from AI...");
        try {
            String json = aiAssistant.generateRecommendations();
            return objectMapper.readValue(json, RecommendationResponse.class);
        } catch (Exception e) {
            LOG.error("Failed to generate recommendations with AI", e);
            // Fallback to empty list or basic data
            return new RecommendationResponse(List.of());
        }
    }
}