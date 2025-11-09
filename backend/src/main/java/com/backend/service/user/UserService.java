package com.backend.service.user;

import com.backend.dto.UserClient;
import com.backend.dto.UserRating;
import com.backend.entity.User;

import java.math.BigDecimal;
import java.util.List;


public interface UserService {
    UserClient findById(Long id);
    List<UserClient> findAll();
    void update(User user);
    boolean deleteById(Long id);
    UserClient findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    void updateBalance(Long userId, java.math.BigDecimal newBalance);
    void updateRating(Long userId, Integer newRating);
    void depositTransaction(Long userId, BigDecimal amount);
    List<UserRating> findTop100UsersByRating();
}
