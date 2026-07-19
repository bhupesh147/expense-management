package com.expense.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpcomingBillDto {

    private String title;

    private BigDecimal amount;

    private LocalDate dueDate;

    private String icon;

}