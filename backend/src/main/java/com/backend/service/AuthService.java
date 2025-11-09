package com.backend.service;

import com.backend.dao.user.UserDao;
import com.backend.dto.UserClient;
import com.backend.entity.User;
import com.backend.mapper.UserToUserClientMapper;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.AuthExceptionCustom;
import org.springframework.security.crypto.bcrypt.BCrypt;

@Component
public class AuthService {
    private final UserDao userDao;
    @Inject
    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public UserClient registration(User user) {
        if (userDao.existsByEmail(user.getEmail())) {
            throw new AuthExceptionCustom("email or password already exist...");
        }

        String hashedPassword = BCrypt.hashpw(user.getPasswordHash(), BCrypt.gensalt());
        user.setPasswordHash(hashedPassword);

        return UserToUserClientMapper.toDto(userDao.save(user));
    }

    public UserClient login(String email, String password) {
        User foundUser = userDao.findByEmail(email)
                .orElseThrow(() ->  new AuthExceptionCustom("User not found"));
        if (!BCrypt.checkpw(password, foundUser.getPasswordHash())) {
            throw new AuthExceptionCustom("email or password incorrect...");
        }
        return UserToUserClientMapper.toDto(foundUser);
    }
}
