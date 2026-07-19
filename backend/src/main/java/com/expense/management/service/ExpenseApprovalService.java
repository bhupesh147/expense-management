package com.expense.management.service;

import java.util.List;

import com.expense.management.dto.request.RejectExpenseRequest;
import com.expense.management.dto.response.ExpenseResponse;

public interface ExpenseApprovalService {

    List<ExpenseResponse> getPendingExpenses();

    List<ExpenseResponse> getAllExpenses();

    ExpenseResponse approveExpense(Long expenseId);

    ExpenseResponse rejectExpense(
            Long expenseId,
            RejectExpenseRequest request);

}