package com.expense.management.service;

import com.expense.management.dto.response.AdminDashboardResponse;
import com.expense.management.dto.response.UserDashboardResponse;

public interface DashboardService {

    UserDashboardResponse getUserDashboard();

    AdminDashboardResponse getAdminDashboard();

}
