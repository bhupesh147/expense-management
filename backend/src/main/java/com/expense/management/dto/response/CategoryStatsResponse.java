package com.expense.management.dto.response;

import lombok.Builder;
import lombok.Getter;


@Getter
@Builder
public class CategoryStatsResponse {


    private long totalCategories;


    private long activeCategories;


    private long unusedCategories;

}
