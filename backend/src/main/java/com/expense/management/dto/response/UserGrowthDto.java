package com.expense.management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserGrowthDto {

    private String month;

    private Long users;

}