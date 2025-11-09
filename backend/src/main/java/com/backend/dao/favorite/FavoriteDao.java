package com.backend.dao.favorite;

import com.backend.entity.Favorite;

import java.util.List;
import java.util.Optional;

public interface FavoriteDao {
    boolean save(Favorite favorite);
    Optional<Favorite> findByUserIdAndCryptoId(Long userId, Long cryptoId);
    boolean deleteByUserIdAndCryptoId(Long userId, Long cryptoId);
    boolean isFavorite(Long userId, Long crypto_id);
    List<Favorite> findByUserId(Long userId);
}
