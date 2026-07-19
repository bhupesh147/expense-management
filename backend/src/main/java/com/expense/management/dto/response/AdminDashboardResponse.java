package com.expense.management.dto.response;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdminDashboardResponse {

    private List<DashboardCardDto> cards;

    private List<RecentRequestDto> recentRequests;

    private List<ApprovalSummaryDto> approvalSummary;

    private List<MonthlyExpenseDto> monthlyExpenseTrend;

    private List<CategoryChartDto> categories;

    private List<RecentUserDto> recentUsers;

    private List<LatestRequestDto> latestRequests;

    private List<UserRegistrationDto> userRegistrationTrend;

}