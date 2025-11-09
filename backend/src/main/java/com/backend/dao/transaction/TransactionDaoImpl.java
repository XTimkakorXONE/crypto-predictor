package com.backend.dao.transaction;

import com.backend.entity.Transaction;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class TransactionDaoImpl implements TransactionDao {

    private final ConnectionFactory connectionFactory;
    private final RsToTransactionMapper rsToTransactionMapper = new RsToTransactionMapper();

    @Inject
    public TransactionDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }


    private static final String SQL_FIND_BY_USER_ID = """
        SELECT * FROM user_management.transactions
        WHERE user_id = ?
        ORDER BY created_at 
    """;

    private static final String SQL_FIND_BY_TYPE = """
        SELECT * FROM user_management.transactions
        WHERE type = ?
        ORDER BY created_at 
    """;

    private static final String SQL_FIND_BY_USER_ID_AND_TYPE = """
        SELECT * FROM user_management.transactions
        WHERE user_id = ? AND type = ?
        ORDER BY created_at 
    """;

    private static final String SQL_FIND_BY_ID = """
        SELECT * FROM user_management.transactions
        WHERE id = ?
    """;

    private static final String SQL_FIND_ALL = """
        SELECT * FROM user_management.transactions
        ORDER BY created_at 
    """;

    private static final String SQL_INSERT = """
        INSERT INTO user_management.transactions (user_id, type, amount, created_at)
        VALUES (?, ?, ?, NOW())
        RETURNING *
    """;

    private static final String SQL_UPDATE = """
        UPDATE user_management.transactions
        SET user_id = ?, type = ?, amount = ?
        WHERE id = ?
    """;

    private static final String SQL_DELETE = """
        DELETE FROM user_management.transactions
        WHERE id = ?
    """;



    @Override
    public List<Transaction> findByUserId(Long userId) {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USER_ID)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsToTransactionMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding transactions by userId", e);
        }
        return list;
    }

    @Override
    public List<Transaction> findByType(Transaction.TransationType type) {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_TYPE)) {
            ps.setString(1, type.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsToTransactionMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding transactions by type", e);
        }
        return list;
    }

    @Override
    public List<Transaction> findByUserIdAndType(Long userId, Transaction.TransationType type) {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USER_ID_AND_TYPE)) {
            ps.setLong(1, userId);
            ps.setString(2, type.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsToTransactionMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding transactions by userId and type", e);
        }
        return list;
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rsToTransactionMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding transaction by id", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Transaction> findAll() {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rsToTransactionMapper.mapper(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all transactions", e);
        }
        return list;
    }

    @Override
    public Transaction save(Transaction entity) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {

            ps.setLong(1, entity.getUserId());
            ps.setString(2, entity.getType().name());
            ps.setBigDecimal(3, entity.getAmount());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rsToTransactionMapper.mapper(rs);
                } else {
                    throw new RuntimeException("Error saving transaction (mapping)");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error saving transaction", e);
        }
    }

    @Override
    public void update(Transaction entity) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            ps.setLong(1, entity.getUserId());
            ps.setString(2, entity.getType().name());
            ps.setBigDecimal(3, entity.getAmount());
            ps.setLong(4, entity.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating transaction", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting transaction", e);
        }
    }
}
