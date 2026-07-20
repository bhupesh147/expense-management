package com.expense.management.service;

import java.util.List;

import com.expense.management.dto.request.CreateCategoryRequest;
import com.expense.management.dto.request.UpdateCategoryRequest;
import com.expense.management.dto.response.CategoryResponse;
import com.expense.management.dto.response.CategoryStatsResponse;

public interface CategoryService {

    CategoryResponse create(CreateCategoryRequest request);

    CategoryResponse update(Long id, UpdateCategoryRequest request);

    void delete(Long id);

    CategoryResponse getById(Long id);

    List<CategoryResponse> getAll();
    
    CategoryStatsResponse getStats();

}