package com.nera.ai.dto;

import java.util.List;

public class ChatResponse {
    public String response;
    public List<SuggestedAction> suggestedActions;

    public ChatResponse(String response, List<SuggestedAction> suggestedActions) {
        this.response = response;
        this.suggestedActions = suggestedActions;
    }

    public static class SuggestedAction {
        public String type;
        public String label;

        public SuggestedAction(String type, String label) {
            this.type = type;
            this.label = label;
        }
    }
}