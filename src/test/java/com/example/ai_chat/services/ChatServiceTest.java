package com.example.ai_chat.services;

import com.example.ai_chat.DTO.responses.ChatResponseDTO;
import com.example.ai_chat.client.AIClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

    @Mock
    private AIClient aiClient;

    @InjectMocks
    private ChatService chatService;

    @Test
    void shouldReturnChatResponseDTO() {

        when(aiClient.sendMessage(
                "Hej",
                "helper",
                "123"
        )).thenReturn("Hej från AI");

        ChatResponseDTO response =
                chatService.processMessage(
                        "Hej",
                        "helper",
                        "123"
                );

        assertEquals("Hej från AI", response.getReply());
    }
}