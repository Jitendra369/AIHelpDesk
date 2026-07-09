package com.aihelpdesk.controller;

import com.aihelpdesk.dto.AIRequestDto;
import com.aihelpdesk.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;

    @PostMapping("/ask")
    public String askAI(@RequestBody AIRequestDto aiRequestDto, @RequestParam(value = "userId", required = false) String userId) {
        return aiService.getAIResponse(aiRequestDto.getQuery(), userId);
    }
}
