package com.backend.service.price_point.price_point_cache;

import com.backend.entity.CachedPrice;

import java.math.BigDecimal;
import java.util.Optional;

public interface PricePointCacheService {
    BigDecimal findCurrentPriceByCryptoIdAndCryptoName(Long cryptoId, String cryptoName);
    void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price);
    Optional<CachedPrice> findLatestByCryptoId(Long cryptoId);
}
