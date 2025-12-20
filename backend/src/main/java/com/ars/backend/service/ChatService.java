package com.ars.backend.service;

import com.ars.backend.request.ChatRequest;
import com.ars.backend.response.ChatResponse;
import com.ars.backend.response.MessageResponse;

import java.util.List;

public interface ChatService {
    ChatResponse chat(String email, ChatRequest request);
    List<MessageResponse> getChatHistory(String email);
    //TODO: Add real AI integration method for generating response
}
