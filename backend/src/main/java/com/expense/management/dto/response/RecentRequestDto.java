package com.expense.management.dto.response;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecentRequestDto {

    private String employee;

    private String category;

    private BigDecimal amount;

    private String status;

}