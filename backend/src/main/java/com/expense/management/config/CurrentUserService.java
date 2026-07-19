package com.expense.management.config;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.expense.management.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class CurrentUserService {

    @PersistenceContext
    private EntityManager entityManager;

    private CustomUserPrincipal getPrincipal() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        return (CustomUserPrincipal) authentication.getPrincipal();
    }

    public Long getCurrentUserId() {
        return getPrincipal().getId();
    }

    public String getCurrentUsername() {
        return getPrincipal().getUsername();
    }

    public User getCurrentUserReference() {

        return entityManager.getReference(
                User.class,
                getCurrentUserId());
    }

}