package com.backend.mapper;

import com.backend.dto.UserRating;
import com.backend.entity.User;

import java.math.BigDecimal;

public class UserToUserRatingMapper {
    public static UserRating toDto(User user) {
        return UserRating.builder()
                .id(user.getId())
                .username(user.getUsername())
                .rating(user.getRating())
                .build();
    }
}
