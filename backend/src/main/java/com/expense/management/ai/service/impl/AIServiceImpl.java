package com.expense.management.ai.service.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.expense.management.ai.dto.AIResponse;
import com.expense.management.ai.dto.ExpenseSummaryResponse;
import com.expense.management.ai.dto.FAQRequest;
import com.expense.management.ai.dto.FAQResponse;
import com.expense.management.ai.prompt.PolicyPromptBuilder;
import com.expense.management.ai.prompt.PromptBuilder;
import com.expense.management.ai.service.AIService;
import com.expense.management.dto.response.UserDashboardResponse;
import com.expense.management.service.DashboardService;

@Service
public class AIServiceImpl implements AIService {

    private final ChatClient chatClient;
    private final DashboardService dashboardService;
    private final PromptBuilder promptBuilder;
    private final PolicyPromptBuilder policyPromptBuilder;
    
    public AIServiceImpl(
            ChatClient.Builder builder,
            DashboardService dashboardService,
            PromptBuilder promptBuilder,
            PolicyPromptBuilder policyPromptBuilder) {

        this.chatClient = builder.build();
        this.dashboardService = dashboardService;
        this.promptBuilder = promptBuilder;
        this.policyPromptBuilder = policyPromptBuilder;
    }

    @Override
    public AIResponse askAI(String prompt) {

        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return new AIResponse(response);
    }
    
    @Override
    public ExpenseSummaryResponse generateExpenseSummary() {

        UserDashboardResponse dashboard =
                dashboardService.getUserDashboard();

        String prompt = promptBuilder.buildExpenseSummaryPrompt(
                dashboard.getBudgetOverview(),
                dashboard.getCategories(),
                dashboard.getRecentExpenses()
        );

        ExpenseSummaryResponse response = chatClient.prompt()
                .user(prompt)
                .call()
                .entity(ExpenseSummaryResponse.class);

        return response;
    }
    
    @Override
    public FAQResponse askPolicyQuestion(FAQRequest request) {

        String prompt =
                policyPromptBuilder.buildPrompt(
                        request.getQuestion());

        String answer =
                chatClient.prompt()
                        .user(prompt)
                        .call()
                        .content();

        FAQResponse response = new FAQResponse();
        response.setAnswer(answer);

        return response;
    }
}