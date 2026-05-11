package com.example.ai_chat.controllers;

import com.example.ai_chat.DTO.responses.ChatResponseDTO;
import com.example.ai_chat.services.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ChatController.class)
class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ChatService chatService;

    @Test
    void shouldReturnAiReply() throws Exception {

        ChatResponseDTO response = new ChatResponseDTO();
        response.setReply("Hej från AI");

        when(chatService.processMessage(anyString(), anyString(), anyString()))
                .thenReturn(response);

        String requestBody = """
                {
                    "message": "Hej",
                    "personality": "helper",
                    "sessionId": "123"
                }
                """;

        mockMvc.perform(post("/api/v1/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reply").value("Hej från AI"));
    }

    @Test
    void shouldReturnBadRequestWhenMessageIsEmpty() throws Exception {

        String requestBody = """
            {
                "message": "",
                "personality": "helper",
                "sessionId": "123"
            }
            """;

        mockMvc.perform(post("/api/v1/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}