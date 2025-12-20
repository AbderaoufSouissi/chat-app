package com.ars.backend.service.impl;

import com.ars.backend.model.Message;
import com.ars.backend.model.User;
import com.ars.backend.repository.MessageRepository;
import com.ars.backend.repository.UserRepository;
import com.ars.backend.request.ChatRequest;
import com.ars.backend.response.ChatResponse;
import com.ars.backend.response.MessageResponse;
import com.ars.backend.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public ChatResponse chat(String email, ChatRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));


        String aiResponse = generateMockResponse(request.prompt());


        Message message = Message.builder()
                .prompt(request.prompt())
                .response(aiResponse)
                .timestamp(LocalDateTime.now())
                .user(user)
                .build();

        messageRepository.save(message);

        return new ChatResponse(aiResponse);
    }

    public List<MessageResponse> getChatHistory(String email) {
        List<Message> messages = messageRepository.findAllByUserEmail(email);

        return messages.stream()
                .map(m -> new MessageResponse(
                        m.getId(),
                        m.getPrompt(),
                        m.getResponse(),
                        m.getTimestamp()
                ))
                .collect(Collectors.toList());
    }

    private String generateMockResponse(String prompt) {
        String lowerPrompt = prompt.toLowerCase();

        if (lowerPrompt.contains("hello") || lowerPrompt.contains("hi")) {
            return "Hello! How can I assist you today?";
        } else if (lowerPrompt.contains("help")) {
            return "I'm here to help! Feel free to ask me anything.";
        } else if (lowerPrompt.contains("weather")) {
            return "I'm a mock AI, so I can't check the weather. But I hope it's sunny where you are!";
        } else if (lowerPrompt.contains("time")) {
            return "The current time on the server is: " + LocalDateTime.now();
        } else if (lowerPrompt.contains("bye") || lowerPrompt.contains("goodbye")) {
            return "Goodbye! Have a great day!";
        } else if (lowerPrompt.contains("name")) {
            return "I'm a Mock AI Assistant, created to help you with your queries!";
        } else if (lowerPrompt.contains("how are you")) {
            return "I'm doing great, thank you for asking! How can I help you?";
        } else {
            return "This is a mock AI response to your message: \"" + prompt + "\". In a real implementation, this would be connected to an LLM like OpenAI or Groq.";
        }
    }
}

