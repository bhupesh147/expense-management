package com.expense.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.expense.management.constant.ExpenseStatus;
import com.expense.management.constant.PaymentMethod;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExpenseResponse {

    private Long id;

    private String title;

    private String description;

    private BigDecimal amount;

    private LocalDate expenseDate;

    private PaymentMethod paymentMethod;

    private Long categoryId;

    private String categoryName;

    // ==========================
    // Approval Information
    // ==========================

    private ExpenseStatus status;

    private LocalDateTime submittedAt;

    private LocalDateTime approvedAt;

    private LocalDateTime rejectedAt;

    private String rejectionReason;

    private Long approvedById;

    private String approvedByName;
}