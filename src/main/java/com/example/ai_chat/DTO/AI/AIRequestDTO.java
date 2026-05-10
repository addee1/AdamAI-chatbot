package com.example.ai_chat.DTO.AI;

import lombok.Data;

import java.util.List;

@Data
public class AIRequestDTO {
    private String model;
    private List<AIMessage> messages;
}
