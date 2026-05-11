package com.example.ai_chat.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AIClientTest {

    private final AIClient aiClient = new AIClient();

    @Test
    void shouldReturnPiratePrompt() {

        String result = aiClient.getSystemPrompt("pirate");

        assertEquals(
                "You are a pirate who always speaks like a pirate.",
                result
        );
    }

    @Test
    void shouldReturnCoderPrompt() {

        String result = aiClient.getSystemPrompt("coder");

        assertEquals(
                "You are a helpful programming assistant.",
                result
        );
    }

    @Test
    void shouldReturnHelperPrompt() {

        String result = aiClient.getSystemPrompt("helper");

        assertEquals(
                "You are a helpful AI assistant.",
                result
        );
    }

    @Test
    void shouldReturnDefaultPrompt() {

        String result = aiClient.getSystemPrompt("unknown");

        assertEquals(
                "You are a friendly and helpful AI assistant.",
                result
        );
    }
}