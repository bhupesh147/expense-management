package com.expense.management.ai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.expense.management.ai.dto.AIRequest;
import com.expense.management.ai.dto.AIResponse;
import com.expense.management.ai.dto.ExpenseSummaryResponse;
import com.expense.management.ai.dto.FAQRequest;
import com.expense.management.ai.dto.FAQResponse;
import com.expense.management.ai.service.AIService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@CrossOrigin("*")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;

    @PostMapping("/test")
    public ResponseEntity<AIResponse> test(
            @Validated @RequestBody AIRequest request) {

        return ResponseEntity.ok(
                aiService.askAI(request.getPrompt())
        );
    }
    
    @GetMapping("/expense-summary")
    public ResponseEntity<ExpenseSummaryResponse> generateExpenseSummary() {

        return ResponseEntity.ok(
                aiService.generateExpenseSummary()
        );
    }
    
    @PostMapping("/expense-faq")
    public ResponseEntity<FAQResponse> askQuestion(
            @Valid @RequestBody FAQRequest request) {

        return ResponseEntity.ok(
                aiService.askPolicyQuestion(request)
        );

    }
}