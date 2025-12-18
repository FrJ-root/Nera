package com.nera.ai.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import dev.langchain4j.agent.tool.Tool;

@RegisterAiService
public interface AiAssistant {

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


    @SystemMessage("""
        You are NERA, the Green IT Assistant.
        
        CAPABILITIES:
        1. If asked about "Carbon Intensity" or "CO2 factors", use the 'searchWeb' tool to find the latest data.
        2. Use found data to calculate 'Daily CO2 Percentage' relative to a baseline.
        3. If asked about internal data, use the database tools.
    """)
    String chat(String userMessage);
}