package com.expense.management.service;

public interface CategoryProjection {

    Long getId();

    String getName();

    String getDescription();

    String getIcon();

    Long getExpenseCount();

}
