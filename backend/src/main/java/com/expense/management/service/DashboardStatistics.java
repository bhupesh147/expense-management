package com.expense.management.service;

import java.math.BigDecimal;

public interface DashboardStatistics {

    BigDecimal getTotalExpense();

    Long getPending();

    Long getApproved();

    Long getRejected();

}
