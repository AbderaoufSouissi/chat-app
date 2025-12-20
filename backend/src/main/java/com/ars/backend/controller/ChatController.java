package com.ars.backend.controller;

import com.ars.backend.request.ChatRequest;
import com.ars.backend.response.ChatResponse;
import com.ars.backend.response.ErrorResponse;
import com.ars.backend.response.MessageResponse;
import com.ars.backend.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody ChatRequest request, Authentication authentication) {
        try {
            String email = authentication.getName();
            ChatResponse response = chatService.chat(email, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/history")
    public ResponseEntity<?> getChatHistory(Authentication authentication) {
        try {
            String email = authentication.getName();
            List<MessageResponse> history = chatService.getChatHistory(email);
            return ResponseEntity.ok(history);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}

