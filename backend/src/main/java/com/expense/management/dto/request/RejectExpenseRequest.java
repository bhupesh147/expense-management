package com.expense.management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RejectExpenseRequest {

    @NotBlank(message = "Rejection reason is required")
    @Size(max = 500)
    private String rejectionReason;

}
