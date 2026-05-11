package com.example.ai_chat.client;

import com.example.ai_chat.DTO.AI.AIMessage;
import com.example.ai_chat.DTO.AI.AIRequestDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AIClient {
    private final RestClient restClient = RestClient.create();
    private final Map<String, List<AIMessage>> memory = new HashMap<>();

    private static final Logger logger = LoggerFactory.getLogger(AIClient.class);
    @Value("${ai.api.key}")
    private String apiKey;

    @Retryable(
            retryFor = Exception.class,
            maxAttempts = 3,
            backoff = @Backoff(
                    delay = 1000,
                    multiplier = 2
            )
    )
    public String sendMessage(String message, String personality, String sessionId) {
        logger.info("Trying AI request...");

        if (sessionId == null || sessionId.isBlank()) {
            sessionId = "default-session";
        }

        // Select system prompt based on chosen personality
        String systemPrompt = getSystemPrompt(personality);

        // gets history for the session
        List<AIMessage> conversation =
                memory.getOrDefault(sessionId, new ArrayList<>());

        // create system message
        AIMessage systemMessage = new AIMessage();
        systemMessage.setRole("system");
        systemMessage.setContent(systemPrompt);

        // create user message
        AIMessage userMessage = new AIMessage();
        userMessage.setRole("user");
        userMessage.setContent(message);

        // add messages to the conversation
        if (conversation.isEmpty()) {
            conversation.add(systemMessage);
        }

        conversation.add(userMessage);

        // create request
        AIRequestDTO request = new AIRequestDTO();
        request.setModel("openrouter/auto");
        request.setMessages(conversation);

        // send request to AI
        Map<String, Object> response = restClient.post()
                .uri("https://openrouter.ai/api/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .body(request)
                .retrieve()
                .body(Map.class);

        // extract AI response
        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.get("choices");
        Map<String, Object> firstChoice = choices.get(0);
        Map<String, Object> messageMap =
                (Map<String, Object>) firstChoice.get("message");
        String content = (String) messageMap.get("content");

        // save AI response to messages
        AIMessage assistantMessage = new AIMessage();
        assistantMessage.setRole("assistant");
        assistantMessage.setContent(content);

        conversation.add(assistantMessage);

        // save in memory
        memory.put(sessionId, conversation);

        return content;
    }

    public String getSystemPrompt(String personality) {

        switch (personality.toLowerCase()) {

            case "pirate":
                return "You are a pirate who always speaks like a pirate.";

            case "coder":
                return "You are a helpful programming assistant.";

            case "helper":
                return "You are a helpful AI assistant.";

            default:
                return "You are a friendly and helpful AI assistant.";
        }
    }
}
