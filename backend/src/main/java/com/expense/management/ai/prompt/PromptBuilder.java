package com.expense.management.ai.prompt;

import java.util.List;

import org.springframework.stereotype.Component;

import com.expense.management.dto.response.BudgetOverviewDto;
import com.expense.management.dto.response.CategoryChartDto;
import com.expense.management.dto.response.RecentExpenseDto;

@Component
public class PromptBuilder {

    public String buildExpenseSummaryPrompt(
            BudgetOverviewDto budget,
            List<CategoryChartDto> categories,
            List<RecentExpenseDto> recentExpenses) {

        StringBuilder prompt = new StringBuilder();

        prompt.append("""
                You are an experienced financial analyst.

                Analyze the following expense information and generate a professional summary.

                Budget Overview

                """);

        prompt.append("Total Budget : ₹")
                .append(budget.getTotalBudget())
                .append("\n");

        prompt.append("Spent : ₹")
                .append(budget.getSpent())
                .append("\n");

        prompt.append("Remaining : ₹")
                .append(budget.getRemaining())
                .append("\n");

        prompt.append("Budget Used : ")
                .append(budget.getUsedPercentage())
                .append("%\n\n");

        prompt.append("Category Breakdown\n");

        for (CategoryChartDto category : categories) {

            prompt.append("- ")
                    .append(category.getName())
                    .append(" : ₹")
                    .append(category.getAmount())
                    .append("\n");
        }

        prompt.append("\nRecent Expenses\n");

        recentExpenses.stream()
                .limit(5)
                .forEach(expense -> {

                    prompt.append("- ")
                            .append(expense.getTitle())
                            .append(" | ")
                            .append(expense.getCategory())
                            .append(" | ₹")
                            .append(expense.getAmount())
                            .append("\n");
                });

        prompt.append("""

        		Return ONLY valid JSON.

        		{
        		  "overallSummary":"",
        		  "highestSpendingCategory":"",
        		  "spendingPattern":"",
        		  "recommendations":[
        		      "",
        		      ""
        		  ],
        		  "spendingScore":0
        		}

        		Rules:

        		1. Return ONLY JSON.
        		2. No markdown.
        		3. No explanation.
        		4. spendingScore should be between 0 and 100.
        		5. Recommendations should contain exactly 2 items.
        		6. Keep overallSummary under 50 words.

        		""");
        return prompt.toString();
    }
}