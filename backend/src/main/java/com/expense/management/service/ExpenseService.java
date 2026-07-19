package com.expense.management.service;

import java.util.List;

import com.expense.management.dto.request.CreateExpenseRequest;
import com.expense.management.dto.request.UpdateExpenseRequest;
import com.expense.management.dto.response.ExpenseResponse;

public interface ExpenseService {

    ExpenseResponse create(CreateExpenseRequest request);

    ExpenseResponse update(Long id,UpdateExpenseRequest request);

    void delete(Long id);

    ExpenseResponse getById(Long id);

    List<ExpenseResponse> getAll();

}