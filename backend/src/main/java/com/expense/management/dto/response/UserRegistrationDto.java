package com.expense.management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRegistrationDto {

    private String month;

    private Long total;

}