package com.expense.management.service;

public interface AdminDashboardStatistics {

    Long getPendingApprovals();

    Long getApprovedToday();

    Long getRejectedToday();

}