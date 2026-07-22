package com.expense.management.ai.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FAQRequest {

    @NotBlank
    private String question;

}