package com.expense.management.ai.prompt;

import org.springframework.stereotype.Component;

@Component
public class PolicyPromptBuilder {

    public String buildPrompt(String question) {

        return """
You are an Expense Management Policy Assistant.

Answer only questions related to expense management.

Company Policy

• Travel reimbursement limit is ₹30,000.

• Food reimbursement is allowed only during official travel.

• Hotel reimbursement requires manager approval.

• Expenses should be submitted within 15 days.

• Approved expenses cannot be edited.

• Rejected expenses can be resubmitted.

Question:

%s

Instructions

Return a concise professional answer.

Maximum 80 words.
"""
.formatted(question);

    }

}