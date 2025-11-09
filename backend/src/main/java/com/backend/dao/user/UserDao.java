package com.backend.dao.user;

import com.backend.dao.CrudRepository;
import com.backend.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDao extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameAndPassword(String username, String passwordHash);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    void updateBalance(Long userId, java.math.BigDecimal newBalance);
    void updateRating(Long userId, Integer rating);
    List<User> findTop100UsersByRating();
}
