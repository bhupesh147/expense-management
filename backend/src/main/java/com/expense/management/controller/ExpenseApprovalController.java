package com.expense.management.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.expense.management.dto.request.RejectExpenseRequest;
import com.expense.management.dto.response.ApiResponse;
import com.expense.management.dto.response.ExpenseResponse;
import com.expense.management.service.ExpenseApprovalService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/expenses")
@CrossOrigin("*")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ExpenseApprovalController {

    private final ExpenseApprovalService expenseApprovalService;

    @GetMapping
    @Operation(summary = "Get all expenses")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getAllExpenses() {

        return ResponseEntity.ok(
                buildResponse(
                        "Expenses fetched successfully",
                        expenseApprovalService.getAllExpenses()));
    }

    @GetMapping("/pending")
    @Operation(summary = "Get all pending expenses")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getPendingExpenses() {

        return ResponseEntity.ok(
                buildResponse(
                        "Pending expenses fetched successfully",
                        expenseApprovalService.getPendingExpenses()));
    }

    @PutMapping("/{expenseId}/approve")
    @Operation(summary = "Approve expense")
    public ResponseEntity<ApiResponse<ExpenseResponse>> approveExpense(
            @PathVariable Long expenseId) {

        return ResponseEntity.ok(
                buildResponse(
                        "Expense approved successfully",
                        expenseApprovalService.approveExpense(expenseId)));
    }

    @PutMapping("/{expenseId}/reject")
    @Operation(summary = "Reject expense")
    public ResponseEntity<ApiResponse<ExpenseResponse>> rejectExpense(
            @PathVariable Long expenseId,
            @Valid @RequestBody RejectExpenseRequest request) {

        return ResponseEntity.ok(
                buildResponse(
                        "Expense rejected successfully",
                        expenseApprovalService.rejectExpense(expenseId, request)));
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