package com.example.ai_chat.controllers;

import com.example.ai_chat.DTO.requests.ChatRequestDTO;
import com.example.ai_chat.DTO.responses.ChatResponseDTO;
import com.example.ai_chat.services.ChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    @PostMapping("/api/v1/chat")
    public ChatResponseDTO chat(@Valid @RequestBody ChatRequestDTO request) {
        return chatService.processMessage(request.getMessage(), request.getPersonality(), request.getSessionId());
    }
}
