package com.nera.ai.resource;

import com.nera.ai.service.AiAssistant;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/v1/ai/chat")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ChatResource {

    @Inject
    AiAssistant aiAssistant;

    public record ChatRequest(String message, String conversationId) {}
    public record ChatResponse(String response, List<String> suggestedActions) {}

    @POST
    public ChatResponse chat(ChatRequest request) {
        String answer = aiAssistant.chat(request.message);

        return new ChatResponse(
                answer,
                List.of("View Dashboard", "Check Anomalies")
        );
    }
}