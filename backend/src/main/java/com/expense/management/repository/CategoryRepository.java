package com.expense.management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.expense.management.entity.Category;
import com.expense.management.service.CategoryProjection;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
    
    @Query("""
    		SELECT COUNT(c)
    		FROM Category c
    		WHERE c.id NOT IN
    		(
    		SELECT e.category.id
    		FROM Expense e
    		)
    		""")
    		long countUnusedCategories();
    
    @Query("""
    	    SELECT
    	        c.id AS id,
    	        c.name AS name,
    	        c.description AS description,
    	        c.icon AS icon,
    	        COUNT(e.id) AS expenseCount
    	    FROM Category c
    	    LEFT JOIN Expense e ON e.category.id = c.id
    	    GROUP BY c.id, c.name, c.description, c.icon
    	    ORDER BY c.name
    	    """)
    	List<CategoryProjection> findAllWithExpenseCount();

}

