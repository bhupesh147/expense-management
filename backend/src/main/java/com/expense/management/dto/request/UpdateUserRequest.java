package com.expense.management.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record UpdateUserRequest(
        @Size(min = 3, max = 100, message = "Username must be between 3 and 100 characters")
        String username,

        @Email(message = "Email should be valid")
        String email,

        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,

        String fullName,
        Set<String> roles,
        Boolean enabled
) {
}
