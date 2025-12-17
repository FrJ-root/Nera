package com.nera.ai.resource;

import com.nera.ai.dto.ChatRequest;
import com.nera.ai.dto.ChatResponse;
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

    @POST
    public ChatResponse chat(ChatRequest request) {
        // 1. Get answer from AI
        String aiReply = aiAssistant.chat(request.message);

        // 2. Create static suggestions (Phase 1) - later AI can generate these too
        List<ChatResponse.SuggestedAction> actions = List.of(
                new ChatResponse.SuggestedAction("VIEW_DASHBOARD", "View Dashboard"),
                new ChatResponse.SuggestedAction("OPTIMIZE_DEVICES", "Optimize Devices")
        );

        return new ChatResponse(aiReply, actions);
    }
}