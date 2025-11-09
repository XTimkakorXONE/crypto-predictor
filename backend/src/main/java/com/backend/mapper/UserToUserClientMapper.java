package com.backend.mapper;

import com.backend.dto.UserClient;
import com.backend.entity.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UserToUserClientMapper {

    public static UserClient toDto(User user) {
        return UserClient.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .balance(user.getBalance())
                .rating(user.getRating())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
