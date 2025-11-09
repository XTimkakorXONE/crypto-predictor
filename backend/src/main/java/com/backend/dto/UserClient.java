package com.backend.dto;

import com.backend.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserClient {
    private Long id;
    private String username;
    private String email;
    private BigDecimal balance;
    private Integer rating;
    private User.Role role;
    private LocalDateTime createdAt;

    public enum Role {
        USER, ADMIN
    }
}
