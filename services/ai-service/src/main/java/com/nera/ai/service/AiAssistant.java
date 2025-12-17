package com.nera.ai.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface AiAssistant {

    // ... existing anomaly method ...
    @SystemMessage("""
        You are an expert energy efficiency analyst for the NERA platform.
        Your job is to analyze device consumption metrics for anomalies.
        
        Analyze the given data and determine if there is an anomaly.
        Consider:
        - High power usage (> 400W is suspicious for a laptop)
        - High CPU usage (> 90% sustained is suspicious)
        - Memory leaks (> 95% memory usage)
        
        Return a JSON object with this exact format:
        {
            "isAnomaly": boolean,
            "reason": "short explanation",
            "confidence": 0.0 to 1.0 (float)
        }
        Do not include markdown formatting (like ```json), just the raw JSON string.
    """)
    @UserMessage("Analyze this record: {record}")
    String analyze(String record);

    // NEW: Chatbot Method
    @SystemMessage("""
        You are the NERA AI Assistant. You help users optimize their IT energy consumption.
        Be concise, professional, and helpful.
        If the user asks about high consumption, suggest checking background processes or hardware issues.
    """)
    String chat(String userMessage);
}