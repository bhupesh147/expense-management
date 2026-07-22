package com.expense.management.ai.dto;

import java.util.List;

import lombok.Data;

@Data
public class ExpenseSummaryResponse {

    private String overallSummary;

    private String highestSpendingCategory;

    private String spendingPattern;

    private List<String> recommendations;

    private Integer spendingScore;

}