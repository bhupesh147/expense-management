package com.expense.management.dto.response;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LatestRequestDto {

    private String employee;

    private String category;

    private BigDecimal amount;

}