package com.backend.dao.crypto;

import com.backend.entity.Crypto;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class CryptoDaoImpl implements CryptoDao {
    private final ConnectionFactory connectionFactory;

    @Inject
    public CryptoDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private final RsToCryptoMapper rsMapper = new RsToCryptoMapper();

    private static final String SQL_FIND_BY_NAME = """
            SELECT * FROM trading.crypto
            WHERE name ILIKE ?
            """;

    private static final String SQL_FIND_TOP10_BY_PRICE = """
            SELECT * FROM trading.crypto
            ORDER BY current_price DESC
            LIMIT 10
            """;

    private static final String SQL_UPDATE_PRICE = """
            UPDATE trading.crypto
            SET current_price = ?
            WHERE id = ?
            """;

    private static final String SQL_FIND_BY_NAME_OR_SYMBOL = """
            SELECT * FROM trading.crypto
            WHERE name ILIKE ? OR symbol ILIKE ?
            """;

    private static final String SQL_FIND_BY_ID = """
            SELECT * FROM trading.crypto
            WHERE id = ?
            """;

    private static final String SQL_FIND_ALL = """
            SELECT * FROM trading.crypto
            """;

    private static final String  SQL_FIND_FAVORITE_CRYPTO_BY_USER_ID = """
        SELECT c.* FROM trading.crypto c 
        JOIN favorites f ON c.id = f.crypto_id 
        WHERE f.user_id = ?
        """;

    private static final String SQL_INSERT = """
    INSERT INTO trading.crypto (name, symbol, current_price, image_url, added_at)
    VALUES (?, ?, ?, ?, ?)
    RETURNING id
    """;


    private static final String SQL_UPDATE = """
    UPDATE trading.crypto
    SET name = ?, symbol = ?, current_price = ?, image_url = ?, added_at = ?
    WHERE id = ?
    """;

    private static final String SQL_DELETE_BY_ID = """
            DELETE FROM trading.crypto
            WHERE id = ?
            """;

    @Override
    public Optional<Crypto> findByName(String name) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_NAME)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rsMapper.mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + SQL_FIND_BY_NAME, e);
        }
    }

    @Override
    public List<Crypto> findTop10ByCurrentPrice() {
        List<Crypto> list = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_TOP10_BY_PRICE)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsMapper.mapper(rs));
                }
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + SQL_FIND_TOP10_BY_PRICE, e);
        }
    }

    @Override
    public void updateCurrentPrice(Integer cryptoId, BigDecimal newPrice) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE_PRICE)) {
            ps.setBigDecimal(1, newPrice);
            ps.setInt(2, cryptoId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing update: " + SQL_UPDATE_PRICE, e);
        }
    }

    @Override
    public List<Crypto> findByNameOrSymbol(String query) {
        List<Crypto> list = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_NAME_OR_SYMBOL)) {
            ps.setString(1, "%" + query + "%");
            ps.setString(2, "%" + query + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsMapper.mapper(rs));
                }
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + SQL_FIND_BY_NAME_OR_SYMBOL, e);
        }
    }

    @Override
    public List<Crypto> findFavoriteCryptosByUserId(Long userId) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_FAVORITE_CRYPTO_BY_USER_ID)) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            List<Crypto> cryptos = new ArrayList<>();
            while (rs.next()) {
                cryptos.add(rsMapper.mapper(rs));
            }
            return cryptos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Optional<Crypto> findById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rsMapper.mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + SQL_FIND_BY_ID, e);
        }
    }

    @Override
    public List<Crypto> findAll() {
        List<Crypto> list = new ArrayList<>();
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_ALL)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rsMapper.mapper(rs));
                }
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + SQL_FIND_ALL, e);
        }
    }

    @Override
    public Crypto save(Crypto entity) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getSymbol());
            ps.setBigDecimal(3, entity.getCurrentPrice());
            ps.setString(4, entity.getImageUrl());
            ps.setTimestamp(5, Timestamp.valueOf(entity.getAddedAt()));
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    entity.setId(rs.getLong(1));
                }
            }

            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing insert: " + SQL_INSERT, e);
        }
    }

    @Override
    public void update(Crypto entity) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getSymbol());
            ps.setBigDecimal(3, entity.getCurrentPrice());
            ps.setString(4, entity.getImageUrl());
            ps.setTimestamp(5, Timestamp.valueOf(entity.getAddedAt()));
            ps.setLong(6, entity.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing update: " + SQL_UPDATE, e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_DELETE_BY_ID)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing delete: " + SQL_DELETE_BY_ID, e);
        }
    }
}
