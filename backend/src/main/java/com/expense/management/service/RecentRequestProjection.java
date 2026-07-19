package com.expense.management.service;

import java.math.BigDecimal;

public interface RecentRequestProjection {

    String getEmployee();

    String getCategory();

    BigDecimal getAmount();

    String getStatus();

}