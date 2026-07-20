package com.expense.management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.expense.management.entity.User;
import com.expense.management.service.RecentUserProjection;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    long count();
    
//    @Query("""
//    		SELECT
//    		MONTH(u.createdAt) as month,
//    		COUNT(u) as total
//    		FROM User u
//    		GROUP BY MONTH(u.createdAt)
//    		ORDER BY MONTH(u.createdAt)
//    		""")
//    		List<UserGrowthProjection> getUserRegistrationTrend();
    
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
    
    @Query("""
    		SELECT u
    		FROM User u
    		ORDER BY u.createdAt DESC
    		""")
    		List<User> findRecentUsers(Pageable pageable);
    
    
}
