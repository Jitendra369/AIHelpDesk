package com.aihelpdesk.service;

import com.aihelpdesk.tools.EmailTool;
import com.aihelpdesk.tools.TicketDatabaseTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIService {

    @Value("classpath:/helpDesk-system.st")
    private Resource systemPromptResource;

    private final ChatClient chatClient;
    private final TicketDatabaseTool ticketDatabaseTool;
    private final EmailTool emailTool;

    public String getAIResponse(String userInput, String userId) {
        log.info("generating the response for the user input " + userInput);
        String aiResponse = chatClient.prompt()
                .user(userInput)
                .advisors(
                        advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userId)
                )
                .tools(ticketDatabaseTool, emailTool)
                .system(systemPromptResource)  // passing the system prompt resource to the chat client
                .call()
                .content();

        return aiResponse;

    }
}
