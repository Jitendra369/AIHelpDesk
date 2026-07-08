package com.aihelpdesk.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIService {

    private final ChatClient chatClient;

    public String getAIResponse(String userInput) {

        String aiResponse = chatClient.prompt()
                .user(userInput)
                .call()
                .content();

        return aiResponse;

    }
}
