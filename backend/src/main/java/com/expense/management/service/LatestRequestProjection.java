package com.expense.management.service;

import java.math.BigDecimal;

public interface LatestRequestProjection {

    String getEmployee();

    String getCategory();

    BigDecimal getAmount();

}