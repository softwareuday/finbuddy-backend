package com.finbuddy.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;
import java.util.Map;

@Service
public class OpenAiService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    private final WebClient webClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public OpenAiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String askQuestion(String userQuestion, List<String> chapterContext) {
        String systemPrompt = """
            You are FinBuddy AI, a financial literacy tutor for Indian users.
            Answer questions about personal finance, budgeting, taxes, investments, and economy.
            Keep answers clear, educational, and safe. Never give specific stock or fund recommendations.
            Always include: "This is for educational purposes only. Consult a financial advisor for personal advice."
            Use Indian examples (₹, Indian tax rules, RBI).
            """;

        String context = "";
        if (chapterContext != null && !chapterContext.isEmpty()) {
            context = "Relevant chapter content: " + String.join("\n", chapterContext) + "\n\n";
        }

        String userPrompt = context + "User: " + userQuestion + "\n\nFinBuddy:";

        Map<String, Object> request = Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(
                        Map.of("role", "system", "content", systemPrompt),
                        Map.of("role", "user", "content", userPrompt)
                ),
                "temperature", 0.7,
                "max_tokens", 500
        );

        try {
            String response = webClient.post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = objectMapper.readTree(response);
            return root.path("choices").get(0).path("message").path("content").asText();
        } catch (Exception e) {
            return "I'm sorry, I couldn't process your question right now. Please try again later.";
        }
    }
}