package com.backend.service.price_point.price_point_cache;

import com.backend.dao.cashed_price.CachedPriceDao;
import com.backend.entity.CachedPrice;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.CacheException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class PricePointCacheServiceImpl implements PricePointCacheService {
    private final CachedPriceDao cachedPriceDao;

    @Inject
    public PricePointCacheServiceImpl(CachedPriceDao cachedPriceDao) {
        this.cachedPriceDao = cachedPriceDao;
    }

    @Override
    public BigDecimal findCurrentPriceByCryptoIdAndCryptoName(Long cryptoId, String cryptoName) throws CacheException {
        Optional<CachedPrice> cached = cachedPriceDao.findLatestByCryptoId(cryptoId);
        if (cached.isPresent() && cached.get().getTimestamp().isAfter(LocalDateTime.now().minusMinutes(3))) {
            return cached.get().getPrice();
        }
        return BigDecimal.ZERO;
    }

    @Override
    public void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price) {
        if (cryptoId == null ) {
            throw new CacheException("cryptoId must not be null");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be not null and not negative");
        }
        cachedPriceDao.saveByCryptoIdAndPrice(cryptoId,price);
    }

    @Override
    public Optional<CachedPrice> findLatestByCryptoId(Long cryptoId) {
        if (cryptoId == null ) {
            throw new CacheException("cryptoId must not be null");
        }
        return cachedPriceDao.findLatestByCryptoId(cryptoId);
    }
}
