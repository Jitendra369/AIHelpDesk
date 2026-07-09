package com.aihelpdesk.service;

import com.aihelpdesk.tools.TicketDatabaseTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIService {

    private final ChatClient chatClient;
    private final TicketDatabaseTool ticketDatabaseTool;

    public String getAIResponse(String userInput) {
        log.info("generating the response for the user input " + userInput);
        String aiResponse = chatClient.prompt()
                .user(userInput)
                .tools(ticketDatabaseTool)
                .call()
                .content();

        return aiResponse;

    }
}
