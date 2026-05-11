package com.example.ai_chat.services;

import com.example.ai_chat.DTO.responses.ChatResponseDTO;
import com.example.ai_chat.client.AIClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final AIClient aiClient;

    public ChatService(AIClient aiClient) {
        this.aiClient = aiClient;
    }
    public ChatResponseDTO processMessage(String message, String personality, String sessionId){


        String aiReply = aiClient.sendMessage(message, personality, sessionId);

        ChatResponseDTO response = new ChatResponseDTO();
        response.setReply(aiReply);

        return response;
    }
}
