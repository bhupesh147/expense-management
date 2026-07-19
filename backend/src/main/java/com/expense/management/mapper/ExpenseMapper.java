package com.expense.management.mapper;

import org.springframework.stereotype.Component;

import com.expense.management.dto.request.CreateExpenseRequest;
import com.expense.management.dto.request.UpdateExpenseRequest;
import com.expense.management.dto.response.ExpenseResponse;
import com.expense.management.entity.Category;
import com.expense.management.entity.Expense;
import com.expense.management.entity.User;

@Component
public class ExpenseMapper {

    /**
     * Create Expense Entity from Request
     */
    public Expense toEntity(CreateExpenseRequest request,
                            User user,
                            Category category) {

        return Expense.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .amount(request.getAmount())
                .expenseDate(request.getExpenseDate())
                .paymentMethod(request.getPaymentMethod())
                .user(user)
                .category(category)
                .build();
    }

    /**
     * Update Existing Expense
     */
    public void updateEntity(Expense expense,
                             UpdateExpenseRequest request,
                             Category category) {

        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setCategory(category);
    }

    /**
     * Convert Entity to Response DTO
     */
    public ExpenseResponse toResponse(Expense expense) {

        return ExpenseResponse.builder()

                .id(expense.getId())
                .title(expense.getTitle())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .expenseDate(expense.getExpenseDate())
                .paymentMethod(expense.getPaymentMethod())

                .categoryId(expense.getCategory().getId())
                .categoryName(expense.getCategory().getName())

                // Approval fields
                .status(expense.getStatus())
                .submittedAt(expense.getSubmittedAt())
                .approvedAt(expense.getApprovedAt())
                .rejectedAt(expense.getRejectedAt())
                .rejectionReason(expense.getRejectionReason())

                .approvedById(
                        expense.getApprovedBy() != null
                                ? expense.getApprovedBy().getId()
                                : null)

                .approvedByName(
                        expense.getApprovedBy() != null
                                ? expense.getApprovedBy().getFullName()
                                : null)

                .build();
    }

}
