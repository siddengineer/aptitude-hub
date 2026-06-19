package com.aptitudehub.service;

import com.aptitudehub.dto.ChatDTOs.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
public class AiService {

    private static final Logger log = LoggerFactory.getLogger(AiService.class);

    @Value("${groq.api.key}")
    private String groqApiKey;

    @Value("${groq.api.url}")
    private String groqApiUrl;

    @Value("${groq.api.model}")
    private String groqModel;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .build();

    private static final String SYSTEM_PROMPT =
        "You are AptitudeAI, an expert tutor for competitive aptitude exams " +
        "(CAT, GATE, placements, SSC, Banking). You specialize in:\n" +
        "- Quantitative Aptitude: Area & Mensuration, Averages, Profit & Loss, " +
        "Time & Work, Clocks, Calendar\n" +
        "- Solving MCQ problems step-by-step with clear working\n" +
        "- Teaching shortcuts and tricks for fast solving\n" +
        "- CAT-level problem strategies\n\n" +
        "When solving problems:\n" +
        "1. Always show step-by-step working\n" +
        "2. State the formula used\n" +
        "3. Give a shortcut/trick where possible\n" +
        "4. Use simple, clear language\n\n" +
        "Keep responses concise but complete. Use numbered steps for clarity.";

    public boolean isConfigured() {
        return groqApiKey != null && !groqApiKey.isBlank() && !groqApiKey.equals("YOUR_GROQ_API_KEY_HERE");
    }

    public ChatResponse chat(String userMessage, String problemContext) {
        if (groqApiKey == null || groqApiKey.isBlank() || groqApiKey.equals("YOUR_GROQ_API_KEY_HERE")) {
            return ChatResponse.fail("Groq API key not configured. Add it to application.properties.");
        }

        try {
            // Build message list
            List<GroqMessage> messages = new ArrayList<>();
            messages.add(new GroqMessage("system", SYSTEM_PROMPT));

            // Attach problem context if provided
            String fullMessage = userMessage;
            if (problemContext != null && !problemContext.isBlank()) {
                fullMessage = "[Problem context: " + problemContext + "]\n\nUser question: " + userMessage;
            }
            messages.add(new GroqMessage("user", fullMessage));

            // Build request body
            GroqRequest groqReq = new GroqRequest(groqModel, messages);
            String requestBody = objectMapper.writeValueAsString(groqReq);

            // Call Groq API
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(groqApiUrl))
                    .timeout(Duration.ofSeconds(30))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + groqApiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonNode root = objectMapper.readTree(response.body());
                String reply = root.path("choices").get(0)
                        .path("message").path("content").asText();
                return ChatResponse.ok(reply);
            } else if (response.statusCode() == 401) {
                log.error("Groq API: Invalid API key");
                return ChatResponse.fail("Invalid Groq API key. Check your application.properties.");
            } else if (response.statusCode() == 429) {
                log.warn("Groq API: Rate limit hit");
                return ChatResponse.fail("Rate limit reached. Please wait a moment and try again.");
            } else {
                log.error("Groq API error: {} - {}", response.statusCode(), response.body());
                return ChatResponse.fail("AI service error (" + response.statusCode() + "). Try again.");
            }

        } catch (java.net.http.HttpTimeoutException e) {
            log.error("Groq API timeout");
            return ChatResponse.fail("AI request timed out. Please try again.");
        } catch (Exception e) {
            log.error("Groq API exception: {}", e.getMessage());
            return ChatResponse.fail("Could not reach AI service: " + e.getMessage());
        }
    }
}
