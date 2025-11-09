package com.backend.dao.user;

import com.backend.entity.User;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class UserDaoImpl implements UserDao{
    private final ConnectionFactory connectionFactory;
    private static final RsToUserMapper rsMapper = new RsToUserMapper();

    @Inject
    public UserDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private static final String SQL_FIND_BY_USERNAME = """
            SELECT * FROM user_management.users
            WHERE username ILIKE ?
            """;

    private static final String SQL_FIND_BY_EMAIL = """
            SELECT * FROM user_management.users
            WHERE email ILIKE ?
            """;

    private static final String SQL_FIND_BY_USERNAME_AND_PASSWORD = """
            SELECT * FROM user_management.users
            WHERE username = ? AND password_hash = ?
            """;

    private static final String SQL_EXISTS_BY_USERNAME = """
            SELECT 1 FROM user_management.users WHERE username = ?
            """;

    private static final String SQL_EXISTS_BY_EMAIL = """
            SELECT 1 FROM user_management.users WHERE email = ?
            """;

    private static final String SQL_UPDATE_BALANCE = """
            UPDATE user_management.users SET balance = ? WHERE id = ?
            """;

    private static final String SQL_UPDATE_RATING = """
            UPDATE user_management.users SET rating = ? WHERE id = ?
            """;

    private static final String SQL_FIND_BY_ID = """
            SELECT * FROM user_management.users WHERE id = ?
            """;

    private static final String SQL_FIND_ALL = """
            SELECT * FROM user_management.users
            """;

    private static final String SQL_INSERT = """
            INSERT INTO user_management.users (username, email, balance, rating, role, created_at, password_hash)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            RETURNING id
            """;

    private static final String SQL_UPDATE = """
            UPDATE user_management.users
            SET username = ?, email = ?, balance = ?, rating = ?, role = ?, created_at = ?, password_hash = ?
            WHERE id = ?
            """;

    private static final String SQL_DELETE_BY_ID = """
            DELETE FROM user_management.users
            WHERE id = ?
            """;

    private static final String SQL_FIND_TOP100_BY_RATING = """
            SELECT * FROM user_management.users
            ORDER BY rating DESC
            LIMIT 100
            """;



    @Override
    public Optional<User> findByUsername(String username) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_USERNAME);) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())  {
                    return Optional.of(new RsToUserMapper().mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findByUsername: " + SQL_FIND_BY_USERNAME, e);
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_EMAIL);){
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())  {
                    return Optional.of(rsMapper.mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findByEmail: " + SQL_FIND_BY_EMAIL, e);
        }
    }

    @Override
    public Optional<User> findByUsernameAndPassword(String username, String passwordHash) {
        try ( Connection connection = connectionFactory.getConnection();
              PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_USERNAME_AND_PASSWORD);){
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())  {
                    return Optional.of(rsMapper.mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error executing findByUsernameAndPassword: " + SQL_FIND_BY_USERNAME_AND_PASSWORD, e);
        }
    }

    @Override
    public boolean existsByUsername(String username) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_EXISTS_BY_USERNAME)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing existsByUsername: " + SQL_EXISTS_BY_USERNAME, e);
        }
    }

    @Override
    public boolean existsByEmail(String email) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_EXISTS_BY_EMAIL)) {
            ps.setString(1,email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing existsByEmail: " + SQL_EXISTS_BY_EMAIL, e);
        }
    }

    @Override
    public void updateBalance(Long userId, BigDecimal newBalance) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE_BALANCE);) {
            ps.setBigDecimal(1, newBalance);
            ps.setLong(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing updateBalance: " + SQL_UPDATE_BALANCE, e);
        }
    }

    @Override
    public void updateRating(Long userId, Integer newRating) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE_RATING)) {
            ps.setInt(1, newRating);
            ps.setLong(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing updateRating: " + SQL_UPDATE_RATING, e);
        }
    }

    @Override
    public List<User> findTop100UsersByRating() {
        List<User> top = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_TOP100_BY_RATING)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())  {
                    top.add(rsMapper.mapper(rs));
                }
                return top;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findById: " + SQL_FIND_BY_ID, e);
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_ID)){
            ps.setLong(1, id);
           try (ResultSet rs = ps.executeQuery()) {
               if (rs.next())  {
                   return Optional.of(new RsToUserMapper().mapper(rs));
               }
               return Optional.empty();
           }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findById: " + SQL_FIND_BY_ID, e);
        }
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL_FIND_ALL)){
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())  {
                    users.add(new RsToUserMapper().mapper(rs));
                }
                return users;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findAll" + SQL_FIND_ALL, e);
        }
    }

    @Override
    public User save(User user) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setBigDecimal(3, user.getBalance());
            ps.setInt(4, user.getRating());
            ps.setString(5, user.getRole().name());
            ps.setTimestamp(6, Timestamp.valueOf(user.getCreatedAt()));
            ps.setString(7, user.getPasswordHash());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setId(rs.getLong(1));
                }
            }

            return user;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing save" + SQL_INSERT, e);
        }
    }


    @Override
    public void update(User user) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setBigDecimal(3, user.getBalance());
            ps.setInt(4, user.getRating());
            ps.setString(5, user.getRole().name());
            ps.setTimestamp(6, Timestamp.valueOf(user.getCreatedAt()));
            ps.setString(7, user.getPasswordHash());
            ps.setLong(8, user.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing update" + SQL_UPDATE, e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_DELETE_BY_ID)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing deleteById" + SQL_UPDATE, e);
        }
    }

}
