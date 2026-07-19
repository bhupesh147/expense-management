package com.expense.management.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.expense.management.config.CurrentUserService;
import com.expense.management.constant.ExpenseStatus;
import com.expense.management.dto.request.RejectExpenseRequest;
import com.expense.management.dto.response.ExpenseResponse;
import com.expense.management.entity.Expense;
import com.expense.management.entity.User;
import com.expense.management.exception.ResourceNotFoundException;
import com.expense.management.mapper.ExpenseMapper;
import com.expense.management.repository.ExpenseRepository;
import com.expense.management.service.ExpenseApprovalService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExpenseApprovalServiceImpl
        implements ExpenseApprovalService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;
    private final CurrentUserService currentUserService;

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getPendingExpenses() {

        return expenseRepository
                .findAllByStatus(ExpenseStatus.PENDING)
                .stream()
                .map(expenseMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getAllExpenses() {

        return expenseRepository
                .findAllByOrderBySubmittedAtDesc()
                .stream()
                .map(expenseMapper::toResponse)
                .toList();

    }

    @Override
    public ExpenseResponse approveExpense(Long expenseId) {

        Expense expense = getPendingExpense(expenseId);

        User admin = currentUserService.getCurrentUserReference();

        expense.setStatus(ExpenseStatus.APPROVED);
        expense.setApprovedAt(LocalDateTime.now());
        expense.setApprovedBy(admin);
        expense.setRejectedAt(null);
        expense.setRejectionReason(null);

        expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Override
    public ExpenseResponse rejectExpense(
            Long expenseId,
            RejectExpenseRequest request) {

        Expense expense = getPendingExpense(expenseId);

        User admin = currentUserService.getCurrentUserReference();

        expense.setStatus(ExpenseStatus.REJECTED);
        expense.setRejectedAt(LocalDateTime.now());
        expense.setApprovedBy(admin);
        expense.setRejectionReason(request.getRejectionReason());
        expense.setApprovedAt(null);

        expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    private Expense getPendingExpense(Long expenseId) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found"));

        if (expense.getStatus() != ExpenseStatus.PENDING) {

            throw new IllegalStateException(
                    "Only pending expenses can be approved or rejected");

        }

        return expense;
    }
}