package com.nera.ai.dto;

import java.util.List;

public class DailyInsightResponse {
    public String summary;
    public List<Highlight> highlights;

    public DailyInsightResponse(String summary, List<Highlight> highlights) {
        this.summary = summary;
        this.highlights = highlights;
    }

    public static class Highlight {
        public String type;
        public String message;

        public Highlight(String type, String message) {
            this.type = type;
            this.message = message;
        }
    }
}