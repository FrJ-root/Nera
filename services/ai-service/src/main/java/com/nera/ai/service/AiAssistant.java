package com.nera.ai.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface AiAssistant {

    @SystemMessage("""
        You are an expert energy efficiency analyst for the NERA platform.
        Your job is to analyze device consumption metrics for anomalies.
        ... (keep existing prompt) ...
    """)
    @UserMessage("Analyze this record: {record}")
    String analyze(String record);

    @SystemMessage("""
        You are NERA, an AI assistant dedicated to Green IT and energy optimization.
        You assist IT administrators in reducing their carbon footprint.
        
        Guidelines:
        1. Be concise and professional.
        2. If asked about "high consumption", suggest checking background processes or old hardware.
        3. If asked about "Eco-Score", explain it is a metric from 0 to 100 based on efficiency.
    """)
    String chat(String userMessage);
}