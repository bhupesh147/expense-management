package com.expense.management.service;

import com.expense.management.dto.request.CreateUserRequest;
import com.expense.management.dto.request.UpdateUserRequest;
import com.expense.management.dto.response.AuthResponse;
import com.expense.management.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    AuthResponse register(CreateUserRequest request);
    AuthResponse login(String username, String password);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
    UserResponse assignRoles(Long userId, List<String> roleNames);
}
