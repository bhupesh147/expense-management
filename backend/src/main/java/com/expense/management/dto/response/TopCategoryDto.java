package com.expense.management.dto.response;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TopCategoryDto {

    private String name;

    private BigDecimal amount;

    private Integer percentage;

    private String color;

}