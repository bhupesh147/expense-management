package com.expense.management.ai.service;

import com.expense.management.ai.dto.AIResponse;
import com.expense.management.ai.dto.ExpenseSummaryResponse;
import com.expense.management.ai.dto.FAQRequest;
import com.expense.management.ai.dto.FAQResponse;

public interface AIService {

    AIResponse askAI(String prompt);
    ExpenseSummaryResponse generateExpenseSummary();
    FAQResponse askPolicyQuestion(FAQRequest request);

}