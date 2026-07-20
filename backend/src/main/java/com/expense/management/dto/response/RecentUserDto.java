package com.expense.management.dto.response;

import lombok.Builder;
import lombok.Data;

//@Data
//@Builder
//public class RecentUserDto {
//
//    private String name;
//
//    private String role;
//
//    private String createdAt;
//
//}

@Data
@Builder
public class RecentUserDto {

    private String name;

    private String role;

    private String joined;

}