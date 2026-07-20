package com.expense.management.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.expense.management.dto.request.CreateCategoryRequest;
import com.expense.management.dto.request.UpdateCategoryRequest;
import com.expense.management.dto.response.ApiResponse;
import com.expense.management.dto.response.CategoryResponse;
import com.expense.management.dto.response.CategoryStatsResponse;
import com.expense.management.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/categories")
@CrossOrigin("*")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create category")
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(
            @Valid @RequestBody CreateCategoryRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(
                        "Category created successfully",
                        categoryService.create(request)));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get all categories")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategories() {

        return ResponseEntity.ok(
                buildResponse(
                        "Categories fetched successfully",
                        categoryService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get category by id")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                buildResponse(
                        "Category fetched successfully",
                        categoryService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update category")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCategoryRequest request) {

        return ResponseEntity.ok(
                buildResponse(
                        "Category updated successfully",
                        categoryService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete category")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(
            @PathVariable Long id) {

        categoryService.delete(id);

        return ResponseEntity.ok(
                buildResponse(
                        "Category deleted successfully",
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

    
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary="Get category statistics")
    public ResponseEntity<ApiResponse<CategoryStatsResponse>> getStats(){


        return ResponseEntity.ok(

            buildResponse(
                "Category stats fetched successfully",
                categoryService.getStats()
            )

        );

    }

}