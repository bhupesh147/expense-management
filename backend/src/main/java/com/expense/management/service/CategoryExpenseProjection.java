package com.expense.management.service;

import java.math.BigDecimal;

public interface CategoryExpenseProjection {

    String getCategory();

    BigDecimal getTotal();

}