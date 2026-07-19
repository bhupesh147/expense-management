package com.expense.management.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.expense.management.config.CurrentUserService;
import com.expense.management.constant.ExpenseStatus;
import com.expense.management.dto.request.CreateExpenseRequest;
import com.expense.management.dto.request.UpdateExpenseRequest;
import com.expense.management.dto.response.ExpenseResponse;
import com.expense.management.entity.Category;
import com.expense.management.entity.Expense;
import com.expense.management.entity.User;
import com.expense.management.exception.ResourceNotFoundException;
import com.expense.management.mapper.ExpenseMapper;
import com.expense.management.repository.CategoryRepository;
import com.expense.management.repository.ExpenseRepository;
import com.expense.management.service.ExpenseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    private final CategoryRepository categoryRepository;

    private final ExpenseMapper expenseMapper;

    private final CurrentUserService currentUserService;

    @Override
    public ExpenseResponse create(CreateExpenseRequest request) {

        User user = currentUserService.getCurrentUserReference();

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        Expense expense = expenseMapper.toEntity(
                request,
                user,
                category);

        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getAll() {

        return expenseRepository
                .findAllByUserId(currentUserService.getCurrentUserId())
                .stream()
                .map(expenseMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ExpenseResponse getById(Long id) {

        Expense expense = expenseRepository
                .findByIdAndUserId(
                        id,
                        currentUserService.getCurrentUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found"));

        return expenseMapper.toResponse(expense);
    }

    @Override
    public ExpenseResponse update(Long id,
                                  UpdateExpenseRequest request) {

        Expense expense = getPendingUserExpense(id);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        expenseMapper.updateEntity(
                expense,
                request,
                category);

        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Override
    public void delete(Long id) {

        Expense expense = getPendingUserExpense(id);

        expenseRepository.delete(expense);
    }

    /**
     * Returns the expense only if it belongs to the current user
     * and is still in PENDING status.
     */
    private Expense getPendingUserExpense(Long expenseId) {

        Expense expense = expenseRepository
                .findByIdAndUserId(
                        expenseId,
                        currentUserService.getCurrentUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found"));

        if (expense.getStatus() != ExpenseStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending expenses can be updated or deleted");
        }

        return expense;
    }
}