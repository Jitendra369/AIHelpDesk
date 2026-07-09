package com.aihelpdesk.tools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailTool {

    @Tool(description = "Sends an email to the specified recipient with the given subject and body.")
    public void sendEmail(
            @ToolParam(description = "this email id is associated with ticket for contact information") String email,
            @ToolParam(description = "this the the summary of the ticket ") String subject,
            @ToolParam(description = "this is the description of the ticket") String body) {

        // Implement email sending logic here
        System.out.println("Sending email to: " + email);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);

        log.info("Email sent to: {}, Subject: {}, Body: {}", email, subject, body);
    }
}
