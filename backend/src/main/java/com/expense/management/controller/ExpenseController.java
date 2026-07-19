package com.expense.management.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.expense.management.dto.request.CreateExpenseRequest;
import com.expense.management.dto.request.UpdateExpenseRequest;
import com.expense.management.dto.response.ApiResponse;
import com.expense.management.dto.response.ExpenseResponse;
import com.expense.management.service.ExpenseService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/expenses")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Create a new expense")
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(
            @Valid @RequestBody CreateExpenseRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse("Expense created successfully", expenseService.create(request)));
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get all expenses")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getAllExpenses() {

        return ResponseEntity.ok(
                buildResponse(
                        "Expenses fetched successfully",
                        expenseService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get expense by id")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                buildResponse(
                        "Expense fetched successfully",
                        expenseService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Update expense")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody UpdateExpenseRequest request) {

        return ResponseEntity.ok(
                buildResponse(
                        "Expense updated successfully",
                        expenseService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Delete expense")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(
            @PathVariable Long id) {

        expenseService.delete(id);

        return ResponseEntity.ok(
                buildResponse(
                        "Expense deleted successfully",
                        null));
    }
    
    private <T> ApiResponse<T> buildResponse(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

    
    
}