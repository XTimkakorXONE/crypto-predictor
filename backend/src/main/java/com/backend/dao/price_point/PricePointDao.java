package com.backend.dao.price_point;

import com.backend.dao.CrudRepository;
import com.backend.entity.PricePoint;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PricePointDao {
    List<PricePoint> findByPeriod(Long cryptoId, LocalDateTime from, LocalDateTime to);
    Optional<PricePoint> findPriceAtCertainMomentByCryptoId(Long cryptoId, LocalDateTime point);
    void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price);
}
