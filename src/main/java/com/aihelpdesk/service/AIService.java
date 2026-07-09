package com.aihelpdesk.service;

import com.aihelpdesk.tools.TicketDatabaseTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIService {

    private final ChatClient chatClient;
    private final TicketDatabaseTool ticketDatabaseTool;
    @Value("classpath:/helpDesk-system.st")
    private Resource systemPromptResource;

    public String getAIResponse(String userInput) {
        log.info("generating the response for the user input " + userInput);
        String aiResponse = chatClient.prompt()
                .user(userInput)
                .tools(ticketDatabaseTool)
                .system(systemPromptResource)  // passing the system prompt resource to the chat client
                .call()
                .content();

        return aiResponse;

    }
}
