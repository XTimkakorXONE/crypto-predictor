package com.backend.service.user;

import com.backend.dao.transaction.TransactionDao;
import com.backend.dao.user.UserDao;
import com.backend.dto.UserClient;
import com.backend.dto.UserRating;
import com.backend.entity.Transaction;
import com.backend.entity.User;
import com.backend.mapper.UserToUserClientMapper;
import com.backend.mapper.UserToUserRatingMapper;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.UserException;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserServiceImpl implements UserService {
    private final UserDao userDao;
    private final TransactionDao transactionDao;

    @Inject
    public UserServiceImpl(UserDao userDao, TransactionDao transactionDao) {
        this.userDao = userDao;
        this.transactionDao = transactionDao;
    }

    @Override
    public UserClient findById(Long id) {
        if (id == null) {
            throw new UserException("User id must not be null");
        }
        User user = userDao.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));
        return UserToUserClientMapper.toDto(user);
    }

    @Override
    public List<UserClient> findAll() {
        List<User> users = userDao.findAll();

        if (users.isEmpty()) {
            throw new UserException("No found (findAll)");
        }

        return users.stream()
                .map(UserToUserClientMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void update(User user) {
        if (user == null || user.getId() == null) {
            throw new UserException("User or id not null (update)");
        }

        User foundUser = userDao.findById(user.getId())
                .orElseThrow(() -> new UserException("User not found with id " + user.getId() + " (update)"));

        foundUser.setUsername(user.getUsername());
        foundUser.setEmail(user.getEmail());
        foundUser.setBalance(user.getBalance());
        foundUser.setRating(user.getRating());
        foundUser.setRole(user.getRole());

        userDao.update(foundUser);
    }

    @Override
    public boolean deleteById(Long id) {
        if (id == null) {
            throw new UserException("User id not null (delete)");
        }

        if (!userDao.findById(id).isPresent()) {
            throw new UserException("User not found with id " + id + " (delete)");
        }

        return userDao.deleteById(id);
    }

    @Override
    public UserClient findByEmail(String email) {
        if (email == null) {
            throw new UserException("Email must not be null");
        }
        User user = userDao.findByEmail(email)
                .orElseThrow(() -> new UserException("Not found email (find by email) " + email ));
        return UserToUserClientMapper.toDto(user);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userDao.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userDao.existsByEmail(email);
    }

    @Override
    public void updateBalance(Long userId, BigDecimal newBalance) {
        if (userId == null || newBalance == null) {
            throw new UserException("User id or balance not null (update balance)");
        }
        User user = userDao.findById(userId)
                .orElseThrow(() -> new UserException("User not found" + userId + " (update balance) " ));
        user.setBalance(newBalance);
        userDao.update(user);
    }

    @Override
    public void updateRating(Long userId, Integer newRating) {
        if (userId == null || newRating == null) {
            throw new UserException("User id or rating not null (update rating)");
        }
        User user = userDao.findById(userId)
                .orElseThrow(() -> new UserException("User not found " + userId + " (update rating)"));
        user.setRating(newRating);
        userDao.update(user);
    }

    @Override
    public void depositTransaction(Long userId, BigDecimal amount) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new  UserException("Not found user by this  id  " + userId));

        BigDecimal newBalance = user.getBalance().add(amount);
        user.setBalance(newBalance);
        userDao.update(user);

        transactionDao.save(Transaction.builder()
                .userId(userId)
                .type(Transaction.TransationType.DEPOSIT)
                .amount(amount.plus())
                .build());
    }

    @Override
    public List<UserRating> findTop100UsersByRating() {
        List<User> users = userDao.findTop100UsersByRating();

        return users.stream()
                .map(UserToUserRatingMapper::toDto)
                 .collect(Collectors.toList());

    }
}
