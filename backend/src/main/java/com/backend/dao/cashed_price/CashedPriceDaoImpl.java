package com.backend.dao.cashed_price;

import com.backend.entity.CachedPrice;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class CashedPriceDaoImpl implements CachedPriceDao {
    private final ConnectionFactory connectionFactory;
    private final RsToCashedPriceMapper rsMapper = new RsToCashedPriceMapper();
    @Inject
    public CashedPriceDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private static final String SQL_UPSERT = """
        INSERT INTO trading.crypto_price_cache (crypto_id, price, timestamp)
        VALUES (?, ?, NOW())
        ON CONFLICT (crypto_id)
        DO UPDATE
        SET price = EXCLUDED.price,
            timestamp = EXCLUDED.timestamp
    """;

    private static final String SQL_FIND_LATEST = """
        SELECT crypto_id, price, timestamp
        FROM trading.crypto_price_cache
        WHERE crypto_id = ?
    """;

    @Override
    public void saveByCryptoIdAndPrice(Long crypto_id, BigDecimal price) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_UPSERT)) {

            ps.setLong(1, crypto_id);
            ps.setBigDecimal(2, price);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error saving cached price", e);
        }
    }

    @Override
    public Optional<CachedPrice> findLatestByCryptoId(Long cryptoId) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_LATEST)) {

            ps.setLong(1, cryptoId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rsMapper.mapper(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding cached price", e);
        }
    }
}
