package com.backend.dao.cashed_price;

import com.backend.entity.CachedPrice;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CachedPriceDao {
    void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price);
    Optional<CachedPrice> findLatestByCryptoId(Long cryptoId);
}
