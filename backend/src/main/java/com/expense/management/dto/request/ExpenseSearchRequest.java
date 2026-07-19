package com.expense.management.dto.request;


import java.math.BigDecimal;
import java.time.LocalDate;

import com.expense.management.constant.PaymentMethod;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseSearchRequest {

    private String keyword;

    private Long categoryId;

    private PaymentMethod paymentMethod;

    private LocalDate fromDate;

    private LocalDate toDate;

    private BigDecimal minAmount;

    private BigDecimal maxAmount;

}