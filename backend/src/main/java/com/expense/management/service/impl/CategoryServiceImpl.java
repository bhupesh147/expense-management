package com.expense.management.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.expense.management.dto.request.CreateCategoryRequest;
import com.expense.management.dto.request.UpdateCategoryRequest;
import com.expense.management.dto.response.CategoryResponse;
import com.expense.management.dto.response.CategoryStatsResponse;
import com.expense.management.entity.Category;
import com.expense.management.exception.BadRequestException;
import com.expense.management.exception.DuplicateResourceException;
import com.expense.management.exception.ResourceNotFoundException;
import com.expense.management.mapper.CategoryMapper;
import com.expense.management.repository.CategoryRepository;
import com.expense.management.repository.ExpenseRepository;
import com.expense.management.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    
    private final ExpenseRepository expenseRepository;

    private final CategoryMapper categoryMapper;
    
    

    @Override
    public CategoryResponse create(CreateCategoryRequest request) {

        if (categoryRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new DuplicateResourceException("Category already exists");
        }

        Category category = categoryMapper.toEntity(request);

        category = categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAll() {

    	return categoryRepository.findAllWithExpenseCount()
    	        .stream()
    	        .map(categoryMapper::toResponse)
    	        .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse update(Long id,
                                   UpdateCategoryRequest request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(
                request.getName().trim(),
                id)) {

            throw new DuplicateResourceException("Category already exists");
        }

        categoryMapper.updateEntity(category, request);

        category = categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    public void delete(Long id) {


        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found"
                        ));


        long expenseCount =
                expenseRepository.countByCategoryId(id);



        if(expenseCount > 0){

            throw new BadRequestException(
                    "Cannot delete category. "
                    + expenseCount
                    + " expenses are associated with this category"
            );

        }


        categoryRepository.delete(category);

    }
    
    @Override
    @Transactional(readOnly = true)
    public CategoryStatsResponse getStats(){


        long total =
                categoryRepository.count();


        long unused =
                categoryRepository.countUnusedCategories();


        long active =
                total - unused;


        return CategoryStatsResponse.builder()

                .totalCategories(total)

                .activeCategories(active)

                .unusedCategories(unused)

                .build();

    }

}