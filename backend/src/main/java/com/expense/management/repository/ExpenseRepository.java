package com.expense.management.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.expense.management.constant.ExpenseStatus;
import com.expense.management.dto.response.LatestRequestDto;
import com.expense.management.dto.response.RecentExpenseDto;
import com.expense.management.entity.Expense;
import com.expense.management.entity.User;
import com.expense.management.service.CategoryExpenseProjection;
import com.expense.management.service.DashboardStatistics;
import com.expense.management.service.LatestRequestProjection;
import com.expense.management.service.MonthlyExpenseProjection;
import com.expense.management.service.RecentRequestProjection;


public interface ExpenseRepository extends
        JpaRepository<Expense, Long>,
        JpaSpecificationExecutor<Expense> {

    // ==========================================
    // Expense APIs
    // ==========================================

    List<Expense> findAllByUserId(Long userId);

    Optional<Expense> findByIdAndUserId(Long expenseId, Long userId);

    List<Expense> findTop5ByUserIdOrderByExpenseDateDesc(Long userId);
    
    List<Expense> findAllByStatus(ExpenseStatus status); 
    List<Expense> findAllByOrderBySubmittedAtDesc();
    
    long countByCategoryId(Long categoryId);
    



    // ==========================================
    // Dashboard Statistics
    // ==========================================

    @Query("""
            SELECT

            COALESCE(SUM(
                CASE
                    WHEN YEAR(e.expenseDate)=YEAR(CURRENT_DATE)
                    AND MONTH(e.expenseDate)=MONTH(CURRENT_DATE)
                    THEN e.amount
                    ELSE 0
                END
            ),0) as totalExpense,

            SUM(CASE WHEN e.status='PENDING' THEN 1 ELSE 0 END) as pending,

            SUM(CASE WHEN e.status='APPROVED' THEN 1 ELSE 0 END) as approved,

            SUM(CASE WHEN e.status='REJECTED' THEN 1 ELSE 0 END) as rejected

            FROM Expense e

            WHERE e.user.id=:userId
            """)
    DashboardStatistics getDashboardStatistics(Long userId);

    @Query("""
            SELECT
            c.name as category,
            SUM(e.amount) as total
            FROM Expense e
            JOIN e.category c
            WHERE e.user.id=:userId
            GROUP BY c.name
            ORDER BY total DESC
            """)
    List<CategoryExpenseProjection> getCategorySummary(Long userId);

    @Query("""
            SELECT
            MONTH(e.expenseDate) as month,
            SUM(e.amount) as total
            FROM Expense e
            WHERE e.user.id=:userId
            GROUP BY MONTH(e.expenseDate)
            ORDER BY MONTH(e.expenseDate)
            """)
    List<MonthlyExpenseProjection> getMonthlyExpense(Long userId);
    
    @Query("""
    		SELECT new com.expense.management.dto.response.RecentExpenseDto(
    		e.title,
    		c.name,
    		e.amount,
    		e.expenseDate,
    		e.status
    		)
    		FROM Expense e
    		JOIN e.category c
    		WHERE e.user.id=:userId
    		ORDER BY e.expenseDate DESC
    		""")
    		List<RecentExpenseDto> getRecentExpenses(
    		        Long userId,
    		        Pageable pageable
    		);
    
    long countByStatus(ExpenseStatus status);

    long countByStatusAndApprovedAtBetween(
            ExpenseStatus status,
            LocalDateTime start,
            LocalDateTime end);

    long countByStatusAndRejectedAtBetween(
            ExpenseStatus status,
            LocalDateTime start,
            LocalDateTime end);
    
    
    
    long countByUserIdAndStatus(Long userId,ExpenseStatus status);

    long countByUserIdAndStatusAndApprovedAtBetween(
    		Long userId,
            ExpenseStatus status,
            LocalDateTime start,
            LocalDateTime end);

    long countByUserIdAndStatusAndRejectedAtBetween(
    		Long userId,
            ExpenseStatus status,
            LocalDateTime start,
            LocalDateTime end);
    
    
    
    @Query("""
    		SELECT
    		u.fullName as employee,
    		c.name as category,
    		e.amount as amount,
    		e.status as status
    		FROM Expense e
    		JOIN e.user u
    		JOIN e.category c
    		ORDER BY e.submittedAt DESC
    		""")
    		List<RecentRequestProjection> getRecentRequests(
    		        Pageable pageable
    		);
    
    
    @Query("""
    		SELECT
    		MONTH(e.expenseDate) as month,
    		SUM(e.amount) as total
    		FROM Expense e
    		GROUP BY MONTH(e.expenseDate)
    		ORDER BY MONTH(e.expenseDate)
    		""")
    		List<MonthlyExpenseProjection> getAdminMonthlyExpense();
    
    @Query("""
    		SELECT
    		c.name as category,
    		SUM(e.amount) as total
    		FROM Expense e
    		JOIN e.category c
    		GROUP BY c.name
    		ORDER BY total DESC
    		""")
    		List<CategoryExpenseProjection> getAdminCategorySummary();
    
    
    @Query("""
    		SELECT
    		u.fullName as employee,
    		c.name as category,
    		e.amount as amount
    		FROM Expense e
    		JOIN e.user u
    		JOIN e.category c
    		ORDER BY e.submittedAt DESC
    		""")
    		List<LatestRequestProjection> getLatestRequests(
    		        Pageable pageable
    		);
    
 
    
    
}