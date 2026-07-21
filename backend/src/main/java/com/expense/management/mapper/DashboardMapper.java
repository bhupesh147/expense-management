package com.expense.management.mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.expense.management.constant.Constants;
import com.expense.management.dto.response.ApprovalSummaryDto;
import com.expense.management.dto.response.CategoryChartDto;
import com.expense.management.dto.response.LatestRequestDto;
import com.expense.management.dto.response.MonthlyExpenseDto;
import com.expense.management.dto.response.RecentExpenseDto;
import com.expense.management.dto.response.RecentRequestDto;
import com.expense.management.dto.response.RecentUserDto;
import com.expense.management.entity.Expense;
import com.expense.management.entity.Role;
import com.expense.management.entity.User;
import com.expense.management.service.CategoryExpenseProjection;
import com.expense.management.service.LatestRequestProjection;
import com.expense.management.service.MonthlyExpenseProjection;
import com.expense.management.service.RecentRequestProjection;
import com.expense.management.service.RecentUserProjection;

@Mapper(componentModel = "spring")
public interface DashboardMapper {

    @Mapping(target = "title", source = "description")
    @Mapping(target = "category", source = "category.name")
    @Mapping(target = "expenseDate", source = "expenseDate")
    @Mapping(target = "status", expression = "java(expense.getStatus().name())")
    @Mapping(target = "icon", expression = "java(getCategoryIcon(expense.getCategory().getName()))")
    RecentExpenseDto toRecentExpenseDto(Expense expense);

    default MonthlyExpenseDto toMonthlyExpenseDto(MonthlyExpenseProjection projection) {

        String month = Month.of(projection.getMonth())
                .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);

        return MonthlyExpenseDto.builder()
                .month(month)
                .amount(projection.getTotal())
                .build();

    }

    default String getCategoryIcon(String category) {

        return switch (category.toLowerCase()) {

            case "food" -> "restaurant";

            case "travel" -> "flight";

            case "fuel" -> "local_gas_station";

            case "shopping" -> "shopping_bag";

            case "bills" -> "receipt_long";

            case "entertainment" -> "movie";

            default -> "payments";
        };

    }
    
    default RecentRequestDto toRecentRequestDto(
            RecentRequestProjection projection) {

        return RecentRequestDto.builder()
                .employee(projection.getEmployee())
                .category(projection.getCategory())
                .amount(projection.getAmount())
                .status(projection.getStatus())
                .build();

    }
    
    default LatestRequestDto toLatestRequestDto(
            LatestRequestProjection projection) {

        return LatestRequestDto.builder()
                .employee(projection.getEmployee())
                .category(projection.getCategory())
                .amount(projection.getAmount())
                .build();

    }
    
//    default UserRegistrationDto toUserRegistrationDto(
//            UserGrowthProjection projection) {
//
//        String month = Month
//                .of(projection.getMonth())
//                .getDisplayName(
//                        TextStyle.SHORT,
//                        Locale.ENGLISH
//                );
//
//        return UserRegistrationDto.builder()
//                .month(month)
//                .total(projection.getTotal())
//                .build();
//
//    }
    
//    default RecentUserDto toRecentUserDto(
//            RecentUserProjection projection) {
//
//        return RecentUserDto.builder()
//                .name(projection.getName())
//                .role(projection.getRole())
//                .createdAt(getJoinedText(projection.getCreatedAt()))
//                .build();
//
//    }
    
    default RecentUserDto toRecentUserDto(User user) {

        return RecentUserDto.builder()

                .name(user.getFullName())

                .role(user.getRoles()
                        .stream()
                        .findFirst()
                        .map(Role::getName)
                        .orElse("USER"))

                .joined(getJoinedText(user.getCreatedAt()))

                .build();
    }
    
     private String getJoinedText(LocalDateTime createdAt) {

        long days = ChronoUnit.DAYS.between(
                createdAt.toLocalDate(),
                LocalDate.now()
        );

        if (days == 0) {
            return "Today";
        }

        if (days == 1) {
            return "Yesterday";
        }

        if (days < 7) {
            return days + " days ago";
        }

        if (days < 14) {
            return "Last Week";
        }

        return createdAt.format(
                DateTimeFormatter.ofPattern("dd MMM yyyy")
        );

    }
    

     default List<CategoryChartDto> toCategoryChartDtos(
    	        List<CategoryExpenseProjection> projections) {

    	    List<CategoryChartDto> result = new ArrayList<>();

    	    for (int i = 0; i < projections.size(); i++) {

    	        CategoryExpenseProjection projection = projections.get(i);

    	        result.add(
    	                CategoryChartDto.builder()
    	                        .name(projection.getCategory())
    	                        .amount(projection.getTotal())
    	                        .color(Constants.COLORS[i % Constants.COLORS.length])
    	                        .build()
    	        );
    	    }

    	    return result;
    	}
    

    
    default ApprovalSummaryDto toApprovalSummaryDto(
            String title,
            Integer value) {

        return ApprovalSummaryDto.builder()
                .title(title)
                .value(value)
                .color(getStatusColor(title))
                .build();

    }
    
    private String getStatusColor(String status) {

        return switch (status.toLowerCase()) {

            case "approved" -> "approved";

            case "pending" -> "pending";

            case "rejected" -> "rejected";

            default -> "default";
        };

    }
}