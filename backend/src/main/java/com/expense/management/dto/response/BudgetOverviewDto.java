package com.expense.management.dto.response;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BudgetOverviewDto {

    private BigDecimal totalBudget;

    private BigDecimal spent;

    private BigDecimal remaining;

    private Integer usedPercentage;

}