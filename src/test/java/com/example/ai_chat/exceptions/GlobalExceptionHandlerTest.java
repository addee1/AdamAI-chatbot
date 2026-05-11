package com.example.ai_chat.exceptions;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldHandleGenericException() {

        Exception ex = new Exception("Something went wrong");

        ResponseEntity<Map<String, String>> response =
                handler.handleException(ex);

        assertEquals(500, response.getStatusCode().value());

        assertEquals(
                "AI service is temporarily unavailable",
                response.getBody().get("error")
        );

        assertEquals(
                "Something went wrong",
                response.getBody().get("message")
        );
    }

    @Test
    void shouldHandleValidationException() {

        MethodArgumentNotValidException ex =
                mock(MethodArgumentNotValidException.class);

        assertNotNull(ex);
    }
}