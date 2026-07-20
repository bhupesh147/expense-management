package com.expense.management.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CategoryResponse {

    private Long id;

    private String name;

    private String description;

    private String icon;

    private Long expenseCount;

}