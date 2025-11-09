package com.backend.service.favorite;

import com.backend.dao.favorite.FavoriteDao;
import com.backend.entity.Favorite;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.FavoriteException;

import java.util.List;

@Component
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteDao favoriteDao;

    @Inject
    public FavoriteServiceImpl(FavoriteDao favoriteDao) {
        this.favoriteDao = favoriteDao;
    }

    @Override
    public boolean save(Favorite favorite) {
        if (favorite == null || favorite.getUserId() == null || favorite.getCryptoId() == null) {
            throw new FavoriteException("Favorite, userId or cryptoId not be null");
        }

        if (this.isFavorite(favorite.getUserId(), favorite.getCryptoId())) return false;

        return favoriteDao.save(favorite);
    }

    @Override
    public Favorite findByUserIdAndCryptoId(Long userId, Long cryptoId) {
        validateUserIdAndCryptoId(userId, cryptoId);

        return favoriteDao.findByUserIdAndCryptoId(userId, cryptoId)
                .orElseThrow(() -> new FavoriteException("Favorite not found with userId: " + userId + ", cryptoId: " + cryptoId));
    }

    @Override
    public boolean deleteByUserIdAndCryptoId(Long userId, Long cryptoId) {
        validateUserIdAndCryptoId(userId, cryptoId);

        return favoriteDao.deleteByUserIdAndCryptoId(userId, cryptoId);
    }

    @Override
    public boolean isFavorite(Long userId, Long cryptoId) {
        validateUserIdAndCryptoId(userId, cryptoId);
        return favoriteDao.isFavorite(userId, cryptoId);
    }

    @Override
    public List<Favorite> findByUserId(Long userId) {
        if (userId == null) {
            throw new FavoriteException("userId not be null");
        }
        return favoriteDao.findByUserId(userId);
    }

    public void validateUserIdAndCryptoId(Long userId, Long cryptoId){
        if (userId == null || cryptoId == null) {
            throw new FavoriteException("userId and cryptoId not be null");
        }
    }

}
