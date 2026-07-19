package com.expense.management.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDashboardResponse {

    private List<DashboardCardDto> cards;
    
    private BudgetOverviewDto budgetOverview;
    
    private List<RecentExpenseDto> recentExpenses;

    private List<CategoryChartDto> categories;

    private List<ApprovalSummaryDto> approvalSummary;

    private List<MonthlyExpenseDto> monthlyExpenseTrend;

    private List<UpcomingBillDto> upcomingBills;

    private List<ActivityDto> activities;

}
