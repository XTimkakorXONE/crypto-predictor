package com.backend.service.price_point.price_point_dao;

import com.backend.entity.PricePoint;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface PricePointDaoService {
    List<PricePoint> findByLastYearsByCryptoId(Long cryptoId);
    List<PricePoint> findByLastMonthsByCryptoId(Long cryptoId);
    List<PricePoint> findByLastWeekByCryptoId(Long cryptoId);
    List<PricePoint> findByLastDayByCryptoId(Long cryptoId);
    PricePoint findPriceAtCertainMomentByCryptoId(Long cryptoId, LocalDateTime point);
    void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price);
}
