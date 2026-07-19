package com.expense.management.dto.response;


import java.math.BigDecimal;
import java.time.LocalDate;

import com.expense.management.constant.ExpenseStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecentExpenseDto {

    private Long id;

    private String title;

    private String category;

    private BigDecimal amount;

    private LocalDate expenseDate;

    private String status;

    private String icon;

    public RecentExpenseDto(
            String title,
            String category,
            BigDecimal amount,
            LocalDate expenseDate,
            ExpenseStatus status
    ) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.status = status.name();
    }

}