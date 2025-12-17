package com.nera.ai.dto;

import java.util.List;

public class RecommendationResponse {
    public List<Recommendation> recommendations;

    public RecommendationResponse(List<Recommendation> recommendations) {
        this.recommendations = recommendations;
    }

    public static class Recommendation {
        public String title;
        public String description;
        public int priority; // 1 = High
        public double potentialSavingKwh;

        public Recommendation(String title, String description, int priority, double saved) {
            this.title = title;
            this.description = description;
            this.priority = priority;
            this.potentialSavingKwh = saved;
        }
    }
}