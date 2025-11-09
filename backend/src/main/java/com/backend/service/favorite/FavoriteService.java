package com.backend.service.favorite;

import com.backend.entity.Favorite;

import java.util.List;
import java.util.Optional;

public interface FavoriteService {
    boolean save(Favorite favorite);
    Favorite findByUserIdAndCryptoId(Long userId, Long cryptoId);
    boolean deleteByUserIdAndCryptoId(Long userId, Long cryptoId);
    boolean isFavorite(Long userId, Long crypto_id);
    List<Favorite> findByUserId(Long userId);
}
