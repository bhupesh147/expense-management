package com.expense.management.mapper;

import org.springframework.stereotype.Component;

import com.expense.management.dto.request.CreateCategoryRequest;
import com.expense.management.dto.request.UpdateCategoryRequest;
import com.expense.management.dto.response.CategoryResponse;
import com.expense.management.entity.Category;

@Component
public class CategoryMapper {

    public Category toEntity(CreateCategoryRequest request) {

        return Category.builder()
                .name(request.getName().trim())
                .description(request.getDescription())
                .build();
    }

    public CategoryResponse toResponse(Category category) {

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    public void updateEntity(Category category,
                             UpdateCategoryRequest request) {

        category.setName(request.getName().trim());
        category.setDescription(request.getDescription());
    }

}