package com.expense.management.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.expense.management.config.CurrentUserService;
import com.expense.management.constant.ExpenseStatus;
import com.expense.management.dto.response.ActivityDto;
import com.expense.management.dto.response.AdminDashboardResponse;
import com.expense.management.dto.response.ApprovalSummaryDto;
import com.expense.management.dto.response.BudgetOverviewDto;
import com.expense.management.dto.response.CategoryChartDto;
import com.expense.management.dto.response.DashboardCardDto;
import com.expense.management.dto.response.LatestRequestDto;
import com.expense.management.dto.response.MonthlyExpenseDto;
import com.expense.management.dto.response.RecentExpenseDto;
import com.expense.management.dto.response.RecentRequestDto;
import com.expense.management.dto.response.RecentUserDto;
import com.expense.management.dto.response.UpcomingBillDto;
import com.expense.management.dto.response.UserDashboardResponse;
import com.expense.management.dto.response.UserRegistrationDto;
import com.expense.management.mapper.DashboardMapper;
import com.expense.management.repository.ExpenseRepository;
import com.expense.management.repository.UserRepository;
import com.expense.management.service.AdminDashboardStatistics;
import com.expense.management.service.DashboardService;
import com.expense.management.service.DashboardStatistics;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ExpenseRepository expenseRepository;
    
    private final UserRepository userRepository;


    private final CurrentUserService currentUserService;

    private final DashboardMapper dashboardMapper;

    @Override
    public UserDashboardResponse getUserDashboard() {

        Long userId = currentUserService.getCurrentUserId();

        DashboardStatistics statistics =
                expenseRepository.getDashboardStatistics(userId);
        

        return UserDashboardResponse.builder()
                .cards(getDashboardCards(statistics))
                .budgetOverview(getBudgetOverview(statistics))
                .recentExpenses(getRecentExpenses(userId))
                .categories(getCategorySummary(userId))
                .approvalSummary(getUserApprovalSummary(userId))
                .monthlyExpenseTrend(getMonthlyExpense(userId))
                .activities(getActivities())
                .upcomingBills(getUpcomingBills())
                .build();
    }

    private List<DashboardCardDto> getDashboardCards(
            DashboardStatistics statistics) {

        return List.of(

                DashboardCardDto.builder()
                        .title("Total Expense")
                        .value("₹" + statistics.getTotalExpense())
                        .subtitle("This Month")
                        .icon("payments")
                        .color("total")
                        .build(),

                DashboardCardDto.builder()
                        .title("Pending Approval")
                        .value(String.valueOf(statistics.getPending()))
                        .subtitle("Waiting for Approval")
                        .icon("hourglass_top")
                        .color("pending")
                        .build(),

                DashboardCardDto.builder()
                        .title("Approved")
                        .value(String.valueOf(statistics.getApproved()))
                        .subtitle("Successfully Approved")
                        .icon("check_circle")
                        .color("approved")
                        .build(),

                DashboardCardDto.builder()
                        .title("Rejected")
                        .value(String.valueOf(statistics.getRejected()))
                        .subtitle("Need Attention")
                        .icon("cancel")
                        .color("rejected")
                        .build()

        );

    }

    
    private List<RecentExpenseDto> getRecentExpenses(Long userId) {

        return expenseRepository.getRecentExpenses(
                userId,
                PageRequest.of(0, 5)
        );

    }
    
    private List<CategoryChartDto> getCategorySummary(Long userId) {

        return dashboardMapper.toCategoryChartDtos(
                expenseRepository.getCategorySummary(userId)
        );

    }

    private List<MonthlyExpenseDto> getMonthlyExpense(Long userId) {

        return expenseRepository
                .getMonthlyExpense(userId)
                .stream()
                .map(dashboardMapper::toMonthlyExpenseDto)
                .toList();

    }

    
    private List<ApprovalSummaryDto> getUserApprovalSummary(Long userId) {

        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();

        long pending = expenseRepository.countByUserIdAndStatus(
                userId,
                ExpenseStatus.PENDING
        );

        long approvedToday = expenseRepository
                .countByUserIdAndStatusAndApprovedAtBetween(
                        userId,
                        ExpenseStatus.APPROVED,
                        start,
                        end
                );

        long rejectedToday = expenseRepository
                .countByUserIdAndStatusAndRejectedAtBetween(
                        userId,
                        ExpenseStatus.REJECTED,
                        start,
                        end
                );

        return List.of(
                ApprovalSummaryDto.builder()
                        .title("Approved")
                        .value((int) approvedToday)
                        .color("green")
                        .build(),

                ApprovalSummaryDto.builder()
                        .title("Pending")
                        .value((int) pending)
                        .color("orange")
                        .build(),

                ApprovalSummaryDto.builder()
                        .title("Rejected")
                        .value((int) rejectedToday)
                        .color("red")
                        .build()
        );
    }
    
    private List<UpcomingBillDto> getUpcomingBills() {

        return Collections.emptyList();

    }

    private List<ActivityDto> getActivities() {

        return Collections.emptyList();

    }

    
    private BudgetOverviewDto getBudgetOverview(DashboardStatistics statistics) {

        BigDecimal totalBudget = BigDecimal.valueOf(50000);

        BigDecimal spent = statistics.getTotalExpense();

        BigDecimal remaining = totalBudget.subtract(spent);

        int percentage = totalBudget.compareTo(BigDecimal.ZERO) == 0
                ? 0
                : spent
                    .multiply(BigDecimal.valueOf(100))
                    .divide(totalBudget, 0, RoundingMode.HALF_UP)
                    .intValue();

        return BudgetOverviewDto.builder()
                .totalBudget(totalBudget)
                .spent(spent)
                .remaining(remaining)
                .usedPercentage(percentage)
                .build();

    }
    
    @Override
    public AdminDashboardResponse getAdminDashboard() {

        long totalUsers = userRepository.count();
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = start.plusDays(1);

        long pending = expenseRepository.countByStatus(ExpenseStatus.PENDING);

        long approvedToday =
                expenseRepository.countByStatusAndApprovedAtBetween(
                        ExpenseStatus.APPROVED,
                        start,
                        end);

        long rejectedToday =
                expenseRepository.countByStatusAndRejectedAtBetween(
                        ExpenseStatus.REJECTED,
                        start,
                        end);

        return AdminDashboardResponse.builder()

                .cards(getAdminDashboardCards(
                        totalUsers,
                        pending, approvedToday, rejectedToday))

                .recentRequests(
                        getRecentRequests())

                .approvalSummary(
                        getApprovalSummary(pending, approvedToday, rejectedToday))

                .monthlyExpenseTrend(
                        getAdminMonthlyExpense())

                .categories(
                        getAdminCategorySummary())

                .recentUsers(
                        getRecentUsers())

                .latestRequests(
                        getLatestRequests())

                .build();

    }
    
    private List<DashboardCardDto> getAdminDashboardCards(
            long totalUsers,
            long pending, long approvedToday, long rejectedToday) {

        return List.of(

                DashboardCardDto.builder()
                        .title("Total Users")
                        .value(String.valueOf(totalUsers))
                        .subtitle("Registered Users")
                        .icon("group")
                        .color("users")
                        .build(),

                DashboardCardDto.builder()
                        .title("Pending Approval")
                        .value(String.valueOf(pending))
                        .subtitle("Need Attention")
                        .icon("pending_actions")
                        .color("pending")
                        .build(),

                DashboardCardDto.builder()
                        .title("Approved Today")
                        .value(String.valueOf(approvedToday))
                        .subtitle("Processed Today")
                        .icon("task_alt")
                        .color("approved")
                        .build(),

                DashboardCardDto.builder()
                        .title("Rejected Today")
                        .value(String.valueOf(rejectedToday))
                        .subtitle("Requires Review")
                        .icon("cancel")
                        .color("rejected")
                        .build()

        );

    }
    
    private List<RecentRequestDto> getRecentRequests() {

        return expenseRepository
                .getRecentRequests(
                        PageRequest.of(0,5))
                .stream()
                .map(dashboardMapper::toRecentRequestDto)
                .toList();

    }
    
    private List<ApprovalSummaryDto> getApprovalSummary(
    		long pending, long approvedToday, long rejectedToday) {

    	 return List.of(

                 ApprovalSummaryDto.builder()
                         .title("Approved")
                         .value((int) approvedToday)
                         .color("green")
                         .build(),

                 ApprovalSummaryDto.builder()
                         .title("Pending")
                         .value((int) pending)
                         .color("orange")
                         .build(),

                 ApprovalSummaryDto.builder()
                         .title("Rejected")
                         .value((int) rejectedToday)
                         .color("red")
                         .build()

         );


    }

    
    private List<MonthlyExpenseDto> getAdminMonthlyExpense() {

        return expenseRepository
                .getAdminMonthlyExpense()
                .stream()
                .map(dashboardMapper::toMonthlyExpenseDto)
                .toList();

    }
    
    private List<CategoryChartDto> getAdminCategorySummary() {

        return dashboardMapper.toCategoryChartDtos(
                expenseRepository.getAdminCategorySummary()
        );

    }
    
    private List<RecentUserDto> getRecentUsers() {

    	return userRepository.findRecentUsers(PageRequest.of(0,4))
        .stream()
        .map(dashboardMapper::toRecentUserDto)
        .toList();

    }
   
    
    
    private List<LatestRequestDto> getLatestRequests() {

        return expenseRepository
                .getLatestRequests(
                        PageRequest.of(0,4))
                .stream()
                .map(dashboardMapper::toLatestRequestDto)
                .toList();

    }

}