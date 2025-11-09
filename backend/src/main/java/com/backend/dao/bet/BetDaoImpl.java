package com.backend.dao.bet;

import com.backend.dto.BetHistory;
import com.backend.entity.Bet;
import com.backend.entity.Crypto;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.BetException;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class BetDaoImpl implements BetDao {
    private final ConnectionFactory connectionFactory;
    private final RsToBetMapper rs = new RsToBetMapper();

    @Inject
    public BetDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private static final String SQL_FIND_BY_USER_ID = """
            SELECT * FROM trading.bets
            WHERE user_id = ?
            ORDER BY resolved_at 
            """;

    private static final String SQL_FIND_BY_USER_ID_AND_STATUS = """
            SELECT * FROM trading.bets
            WHERE user_id = ?
                AND status = ?
            """;

    private static final String SQL_FIND_BY_STATUS= """
            SELECT * FROM trading.bets 
            WHERE status = ?
            """;

    private static final String SQL_FIND_RECENT_BETS_BY_USER_ID = """
            SELECT * FROM trading.bets
            WHERE user_id = ?
            ORDER BY created_at DESC LIMIT ?
            """;

    private static final String SQL_UPDATE_BETS_RESULT_AND_USER_BALANCE = """
            WITH updated_bet AS (
            UPDATE trading.bets
                  SET 
                       end_price = ?,
                       status = ?,
                       resolved_at = NOW(),
                       result = CASE
                           WHEN ? = 'WON' THEN amount * coefficient
                           WHEN ? = 'LOST' THEN amount * coefficient
                           WHEN ? = 'CANCELLED' THEN 0
                           ELSE result
                       END
            WHERE id = ?
                   RETURNING user_id, result
            )
            UPDATE user_management.users u
            SET balance = u.balance + ub.result
            FROM updated_bet ub
            WHERE u.id = ub.user_id;
            """;

    private static final String SQL_BETS_BY_USER_ID_AND_STATUS = """
            SELECT COUNT(*) FROM trading.bets
            WHERE user_id = ?
                AND status = ?
            """;

    private static final String SQL_AMOUNT_BY_USER_ID_AND_STATUS = """
            SELECT SUM(amount * coefficient) FROM trading.bets
            WHERE user_id = ?
             AND status = ?
            """;

    private static final String SQL_FIND_BY_ID = """
            SELECT * FROM trading.bets
            WHERE id = ?
            """;

    private static final String SQL_FIND_ALL_BETS = "SELECT * FROM trading.bets";

    private static final String SQL_SAVE = """
            INSERT INTO trading.bets (user_id, crypto_id, direction, start_price, amount, coefficient, status, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String SQL_UPDATE = """
            UPDATE trading.bets
            SET user_id=?, crypto_id=?, direction=?, start_price=?, end_price=?, amount=?, coefficient=?, status=?, created_at=?, resolved_at=?
            WHERE id=?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM trading.bets
            WHERE id = ?
            """;

    private static final String SQL_FIND_TOP10_BY_BET_COUNT = """
            SELECT c.id, c.name, c.symbol, COUNT(b.id) AS bet_count
            FROM trading.crypto c
            JOIN trading.bets b ON b.crypto_id = c.id
            GROUP BY c.id, c.name, c.symbol
            ORDER BY bet_count DESC
            LIMIT 10;
    """;

    private static final String SQL_FIND_HISTORY_BET_BY_CRYPTO_ID = """
            SELECT
                 b.id AS bet_id,
                 c.id AS crypto_id,
                 c.name AS crypto_name,
                 c.symbol AS crypto_symbol,
                 b.amount AS bet_amount,
                 b.coefficient AS bet_coefficient,
                 b.created_at AS created_at,
                 b.resolved_at AS resolved_at,
                 (b.amount * b.coefficient) AS jackpot
             FROM trading.bets b
             JOIN trading.crypto c ON b.crypto_id = c.id
             WHERE b.user_id = ?
             ORDER BY b.created_at DESC;
            """;

    @Override
    public List<Bet> findByUserId(Long userId) {
        List<Bet> bets = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_USER_ID)) {
            ps.setLong(1, userId);
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    bets.add(rs.mapper(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findByUserId: " + SQL_FIND_BY_USER_ID, e);
        }
        return bets;
    }

    @Override
    public List<Bet> findByUserIdAndStatus(Long userId, Bet.BetStatus status) {
        List<Bet> bets = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_USER_ID_AND_STATUS)) {
            ps.setLong(1, userId);
            ps.setString(2, status.name());
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    bets.add(rs.mapper(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findByUserIdAndStatus: " + SQL_FIND_BY_USER_ID_AND_STATUS, e);
        }
        return bets;
    }

    @Override
    public List<Bet> findBetsByStatus(Bet.BetStatus status) {
        List<Bet> bets = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_STATUS)) {
            ps.setString(1, status.name());
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    bets.add(rs.mapper(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findBetsByStatus: " + SQL_FIND_BY_STATUS, e);
        }
        return bets;
    }

    // Тут спорное решение, но пока сделаю так
    @Override
    public void updateBetResultAndUserBalance(Long betId, BigDecimal endPrice, Bet.BetStatus status) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE_BETS_RESULT_AND_USER_BALANCE)) {
            connection.setAutoCommit(false);
            ps.setBigDecimal(1, endPrice != null ? endPrice : BigDecimal.ZERO);
            ps.setString(2, status.name());
            ps.setString(3, status.name());
            ps.setString(4, status.name());
            ps.setString(5, status.name());
            ps.setLong(6, betId);

            int updatedRows = ps.executeUpdate();

            if (updatedRows == 0) {
                connection.rollback();
                throw new BetException("Bet not found or user not found for betId: " + betId);
            }
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing updateBetResult: " + SQL_UPDATE_BETS_RESULT_AND_USER_BALANCE, e);
        }
    }

    @Override
    public List<Bet> findRecentBetsByUserId(Long userId, int limit) {
        List<Bet> bets = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_RECENT_BETS_BY_USER_ID)) {
            ps.setLong(1, userId);
            ps.setLong(2, limit);
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    bets.add(rs.mapper(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findRecentBetsByUserId: " + SQL_FIND_RECENT_BETS_BY_USER_ID, e);
        }
        return bets;
    }

    @Override
    public Integer countBetsByUserIdAndStatus(Long userId, Bet.BetStatus status) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_BETS_BY_USER_ID_AND_STATUS)) {
            ps.setLong(1, userId);
            ps.setString(2, status.name());
            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing countWonBetsByUserId: " + SQL_BETS_BY_USER_ID_AND_STATUS, e);
        }
        return 0;
    }

    @Override
    public BigDecimal findAmountByUserIdAndStatus(Long userId, Bet.BetStatus status) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_AMOUNT_BY_USER_ID_AND_STATUS)) {
            ps.setLong(1, userId);
            ps.setString(2, status.name());
            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    BigDecimal val = resultSet.getBigDecimal(1);
                    return val != null ? val : BigDecimal.ZERO;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing getAmountWonByUserId: " + SQL_AMOUNT_BY_USER_ID_AND_STATUS, e);
        }
        return BigDecimal.ZERO;
    }

    @Override
    public List<Crypto> findTop10CryptoIdsByBetCount() {
        List<Crypto> top = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_TOP10_BY_BET_COUNT);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                top.add(Crypto.builder()
                        .id(rs.getLong("id"))
                        .name(rs.getString("name"))
                        .symbol(rs.getString("symbol"))
                        .build());
            }
            return top;
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching top 10 cryptos", e);
        }
    }

    @Override
    public List<BetHistory> findHistoryBetsByCryptoId(Long CryptoId) {
        List<BetHistory> bet = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_HISTORY_BET_BY_CRYPTO_ID);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                bet.add(BetHistory.builder()
                        .betId(rs.getLong("bet_id"))
                        .cryptoId(rs.getLong("crypto_id"))
                        .cryptoName(rs.getString("crypto_name"))
                        .cryptoSymbol(rs.getString("crypto_symbol"))
                        .amount(rs.getBigDecimal("bet_amount"))
                        .coefficient(rs.getBigDecimal("bet_coefficient"))
                        .createdAt(rs.getTimestamp("created_at").toLocalDateTime())
                        .resolvedAt(rs.getTimestamp("resolved_at").toLocalDateTime())
                        .jackpot(rs.getBigDecimal("jackpot"))
                        .build());
            }
            return bet;
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching bet history", e);
        }
    }

    @Override
    public Optional<Bet> findById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setLong(1, id);
            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(rs.mapper(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findById: " + SQL_FIND_BY_ID, e);
        }
        return Optional.empty();
    }

    @Override
    public List<Bet> findAll() {
        List<Bet> bets = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             Statement ps = connection.createStatement();
             ResultSet resultSet = ps.executeQuery(SQL_FIND_ALL_BETS)) {
            while (resultSet.next()) {
                bets.add(rs.mapper(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing findAll: " + SQL_FIND_ALL_BETS, e);
        }
        return bets;
    }

    @Override
    public Bet save(Bet bet) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_SAVE, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, bet.getUserId());
            ps.setLong(2, bet.getCryptoId());
            ps.setBoolean(3, bet.getDirection());
            ps.setBigDecimal(4, bet.getStartPrice());
            ps.setBigDecimal(5, bet.getAmount());
            ps.setBigDecimal(6, bet.getCoefficient());
            ps.setString(7, bet.getStatus().name());
            ps.setTimestamp(8, Timestamp.valueOf(bet.getCreatedAt()));
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    bet.setId(keys.getLong(1));
                }
            }
            return bet;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing save: " + SQL_SAVE, e);
        }
    }

    @Override
    public void update(Bet bet) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE)) {
            ps.setLong(1, bet.getUserId());
            ps.setLong(2, bet.getCryptoId());
            ps.setBoolean(3, bet.getDirection());
            ps.setBigDecimal(4, bet.getStartPrice());
            ps.setBigDecimal(5, bet.getEndPrice());
            ps.setBigDecimal(6, bet.getAmount());
            ps.setBigDecimal(7, bet.getCoefficient());
            ps.setString(8, bet.getStatus().name());
            ps.setTimestamp(9, Timestamp.valueOf(bet.getCreatedAt()));
            ps.setTimestamp(10, bet.getResolvedAt() != null ? Timestamp.valueOf(bet.getResolvedAt()) : null);
            ps.setLong(11, bet.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing update: " + SQL_UPDATE, e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_DELETE)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing deleteById: " + SQL_DELETE, e);
        }
    }
}
