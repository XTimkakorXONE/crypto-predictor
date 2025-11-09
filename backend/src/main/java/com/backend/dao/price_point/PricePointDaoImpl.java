package com.backend.dao.price_point;

import com.backend.entity.PricePoint;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class PricePointDaoImpl  implements PricePointDao{
    private final ConnectionFactory connectionFactory;
    private final PricePointMapper pricePointMapper = new PricePointMapper();

    @Inject
    public PricePointDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private static final String SQL_FIND_BY_PERIOD = """
            SELECT *
            FROM analytics.price_points
            WHERE crypto_id = ?
            AND timestamp BETWEEN ? and ?
            Order by timestamp ASC            
            """;

    private static final String SQL_FIND_PRICE_AT_CERTAIN_MOMENT = """
        SELECT id, crypto_id, price, timestamp 
        FROM analytics.price_points
        WHERE crypto_id = ?
        AND timestamp <= ?
        ORDER BY timestamp DESC
        LIMIT 1
        """;

    private static final String SQL_INSERT_PRICE_POINT = """
        INSERT INTO analytics.price_points (crypto_id, price, timestamp)
        VALUES (?, ?, NOW())
        """;

    @Override
    public List<PricePoint> findByPeriod(Long cryptoId, LocalDateTime from, LocalDateTime to) {
        List<PricePoint> pricePoints  = new ArrayList<>();
        try (Connection  connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_BY_PERIOD)) {
            ps.setLong(1,  cryptoId);
            ps.setTimestamp(2, Timestamp.valueOf(from));
            ps.setTimestamp(3, Timestamp.valueOf(to));
            try (ResultSet rs  = ps.executeQuery()) {
                while (rs.next()) {
                    pricePoints.add(pricePointMapper.mapper(rs));
                }
                return pricePoints;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<PricePoint> findPriceAtCertainMomentByCryptoId(Long cryptoId, LocalDateTime point) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_FIND_PRICE_AT_CERTAIN_MOMENT)) {
            ps.setLong(1, cryptoId);
            ps.setTimestamp(2, Timestamp.valueOf(point));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(pricePointMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching price at specific moment", e);
        }
        return Optional.empty();
    }

    @Override
    public void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_INSERT_PRICE_POINT)) {
            ps.setLong(1, cryptoId);
            ps.setBigDecimal(2, price);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error saving new price point", e);
        }
    }
}
