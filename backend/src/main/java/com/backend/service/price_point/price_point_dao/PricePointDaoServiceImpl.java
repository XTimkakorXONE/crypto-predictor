package com.backend.service.price_point.price_point_dao;

import com.backend.dao.price_point.PricePointDao;
import com.backend.entity.PricePoint;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.PricePointException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class PricePointDaoServiceImpl implements PricePointDaoService {
    private final PricePointDao pricePointDao;

    @Inject
    public PricePointDaoServiceImpl(PricePointDao pricePointDao) {
        this.pricePointDao = pricePointDao;
    }

    @Override
    public List<PricePoint> findByLastYearsByCryptoId(Long cryptoId) {
        validateCryptoId(cryptoId);
        LocalDateTime to = LocalDateTime.now();
        LocalDateTime from = to.minusYears(6);
        return pricePointDao.findByPeriod(cryptoId,from, to);
    }

    @Override
    public List<PricePoint> findByLastMonthsByCryptoId(Long cryptoId) {
        validateCryptoId(cryptoId);

        LocalDateTime to = LocalDateTime.now();
        LocalDateTime from = to.minusMonths(6);
        return pricePointDao.findByPeriod(cryptoId, from, to);
    }

    @Override
    public List<PricePoint> findByLastWeekByCryptoId(Long cryptoId) {
        validateCryptoId(cryptoId);
        LocalDateTime to = LocalDateTime.now();
        LocalDateTime from = to.minusWeeks(1);
        return pricePointDao.findByPeriod(cryptoId,from, to);
    }

    @Override
    public List<PricePoint> findByLastDayByCryptoId(Long cryptoId) {
        validateCryptoId(cryptoId);
        LocalDateTime to = LocalDateTime.now();
        LocalDateTime from = to.minusDays(1);
        return pricePointDao.findByPeriod(cryptoId,from, to);
    }

    @Override
    public PricePoint findPriceAtCertainMomentByCryptoId(Long cryptoId, LocalDateTime point) {
        validateCryptoId(cryptoId);

        return pricePointDao.findPriceAtCertainMomentByCryptoId(cryptoId, point)
                .orElseThrow(() -> new PricePointException("This Price point with crypto id: " +
                        cryptoId + "doesn't exist"));
    }

    @Override
    public void saveByCryptoIdAndPrice(Long cryptoId, BigDecimal price) {
        validateCryptoId(cryptoId);
        validatePrice(price);

        pricePointDao.saveByCryptoIdAndPrice(cryptoId, price);
    }

    private void validateCryptoId(Long cryptoId) {
        if (cryptoId == null || cryptoId <= 0) {
            throw new IllegalArgumentException("Invalid cryptoId: " + cryptoId);
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price couldn't be less 0");
        }
    }
}
