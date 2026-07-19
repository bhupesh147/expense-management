package com.expense.management.service;

import java.math.BigDecimal;

public interface MonthlyExpenseProjection {

    Integer getMonth();

    BigDecimal getTotal();

}
