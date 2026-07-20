package com.expense.management.mapper;

import org.springframework.stereotype.Component;

import com.expense.management.dto.request.CreateCategoryRequest;
import com.expense.management.dto.request.UpdateCategoryRequest;
import com.expense.management.dto.response.CategoryResponse;
import com.expense.management.entity.Category;
import com.expense.management.service.CategoryProjection;

@Component
public class CategoryMapper {

    public Category toEntity(CreateCategoryRequest request) {

        return Category.builder()
                .name(request.getName().trim())
                .description(request.getDescription() != null
                        ? request.getDescription().trim()
                        : null)
                .icon(request.getIcon())
                .build();
    }

    public CategoryResponse toResponse(Category category) {

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .icon(category.getIcon())
                .build();
    }

    public void updateEntity(Category category,
                             UpdateCategoryRequest request) {

        category.setName(request.getName().trim());

        category.setDescription(
                request.getDescription() != null
                        ? request.getDescription().trim()
                        : null
        );

        category.setIcon(request.getIcon());
    }
    
    public CategoryResponse toResponse(CategoryProjection projection) {

        return CategoryResponse.builder()
                .id(projection.getId())
                .name(projection.getName())
                .description(projection.getDescription())
                .icon(projection.getIcon())
                .expenseCount(projection.getExpenseCount())
                .build();
    }

}