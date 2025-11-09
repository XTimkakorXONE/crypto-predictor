package com.backend.dao.favorite;

import com.backend.entity.Favorite;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class FavoriteDaoImpl implements FavoriteDao{
    private final ConnectionFactory connectionFactory;
    private final RsToFavoriteMapper rsToFavoriteMapper = new RsToFavoriteMapper();

    @Inject
    public FavoriteDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    private static final String SQL_FIND_BY_USER_AND_CRYPTO = """
        SELECT * FROM user_management.favorites
        WHERE user_id = ? AND crypto_id = ?
    """;

    private static final String SQL_INSERT_FAVORITE = """
        INSERT INTO user_management.favorites (user_id, crypto_id)
        VALUES (?, ?)
    """;

    private static final String SQL_DELETE_FAVORITE = """
        DELETE FROM user_management.favorites
        WHERE user_id = ? AND crypto_id = ?
    """;

    private static final String SQL_FIND_BY_USER = """
        SELECT * FROM user_management.favorites
        WHERE user_id = ?
    """;

    @Override
    public Optional<Favorite> findByUserIdAndCryptoId(Long userId, Long cryptoId) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USER_AND_CRYPTO)) {
            ps.setLong(1, userId);
            ps.setLong(2, cryptoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rsToFavoriteMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding favorite by userId and cryptoId", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean save(Favorite favorite) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT_FAVORITE)) {
            ps.setLong(1, favorite.getUserId());
            ps.setLong(2, favorite.getCryptoId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error saving favorite", e);
        }
    }

    @Override
    public boolean deleteByUserIdAndCryptoId(Long userId, Long cryptoId) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE_FAVORITE)) {
            ps.setLong(1, userId);
            ps.setLong(2, cryptoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting favorite", e);
        }
    }

    @Override
    public boolean isFavorite(Long userId, Long cryptoId) {
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USER_AND_CRYPTO)) {
            ps.setLong(1, userId);
            ps.setLong(2, cryptoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Error finding favorites by userId", e);
        }
    }

    @Override
    public List<Favorite> findByUserId(Long userId) {
        List<Favorite> favorites = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_USER)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    favorites.add(rsToFavoriteMapper.mapper(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding favorites by userId", e);
        }
        return favorites;
    }
}
