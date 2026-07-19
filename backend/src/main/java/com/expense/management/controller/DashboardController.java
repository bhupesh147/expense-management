package com.expense.management.controller;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.management.dto.response.AdminDashboardResponse;
import com.expense.management.dto.response.ApiResponse;
import com.expense.management.dto.response.UserDashboardResponse;
import com.expense.management.service.DashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/user")
    public ResponseEntity<ApiResponse<UserDashboardResponse>> getUserDashboard() {

        UserDashboardResponse response =
                dashboardService.getUserDashboard();

        return ResponseEntity.ok(

        		buildResponse(
                        "Dashboard fetched successfully.",
                        response
                )

        );

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<ApiResponse<AdminDashboardResponse>> getAdminDashboard() {

        AdminDashboardResponse response =
                dashboardService.getAdminDashboard();

        return ResponseEntity.ok(
                buildResponse(
                        "Admin dashboard fetched successfully.",
                        response
                )
        );

    }
    
    private <T> ApiResponse<T> buildResponse(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

}