package com.expense.management.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

public interface RecentUserProjection {

    String getName();

    String getRole();

    LocalDateTime getCreatedAt();
    
    @Query("""
    		SELECT
    		u.fullName as name,
    		r.name as role,
    		u.createdAt as createdAt
    		FROM User u
    		JOIN u.roles r
    		ORDER BY u.createdAt DESC
    		""")
    		List<RecentUserProjection> getRecentUsers(Pageable pageable);

}