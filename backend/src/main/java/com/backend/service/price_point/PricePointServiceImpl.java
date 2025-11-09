package com.backend.service.price_point;

import com.backend.entity.CachedPrice;
import com.backend.entity.PricePoint;
import com.backend.service.price_point.price_point_API.PricePointApiService;
import com.backend.service.price_point.price_point_API.PricePointApiServiceImpl;
import com.backend.service.price_point.price_point_cache.PricePointCacheService;
import com.backend.service.price_point.price_point_dao.PricePointDaoService;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class PricePointServiceImpl implements PricePointService{
    private final PricePointCacheService pricePointCacheService;
    private final PricePointApiService pricePointApiService = new PricePointApiServiceImpl();
    private final PricePointDaoService pricePointDaoService;

    @Inject
    public PricePointServiceImpl(PricePointCacheService pricePointCacheService,
                                 PricePointDaoService pricePointDaoService) {
        this.pricePointCacheService = pricePointCacheService;
        this.pricePointDaoService = pricePointDaoService;
    }


    @Override
    public BigDecimal findCurrentPriceByCryptoIdAndCryptoName(Long cryptoId, String cryptoName) {
        Optional<CachedPrice> cached = pricePointCacheService.findLatestByCryptoId(cryptoId);
        if (cached.isPresent() && cached.get().getTimestamp().isAfter(LocalDateTime.now().minusMinutes(1))) {
            if (cached.get().getPrice().compareTo(BigDecimal.ZERO) != 0) {
                return cached.get().getPrice();
            }
        }

        PricePoint pricePoint = pricePointDaoService.findPriceAtCertainMomentByCryptoId(cryptoId, LocalDateTime.now());
        if (pricePoint.getTimestamp().isAfter(LocalDateTime.now().minusMinutes(2))) {
            return pricePoint.getPrice();
        }

        BigDecimal price = pricePointApiService.findCurrentPriceByCryptoName(cryptoName);

        pricePointCacheService.saveByCryptoIdAndPrice(cryptoId, price);
        pricePointDaoService.saveByCryptoIdAndPrice(cryptoId, price);

        return price;
    }

    @Override
    public Map<String, BigDecimal> getCurrentPrices(Map<String, Long> mapCryptoNameAndCryptoId) {
        Map<String, BigDecimal> prices = new HashMap<>();
        JsonNode response = pricePointApiService.getCurrentPrices(mapCryptoNameAndCryptoId);

        for (Map.Entry<String, Long> entry: mapCryptoNameAndCryptoId.entrySet()) {
            String cryptoName = entry.getKey();
            Long cryptoId = entry.getValue();

            Optional<CachedPrice> cached = pricePointCacheService.findLatestByCryptoId(cryptoId);
            if (cached.isPresent() && cached.get().getTimestamp().isAfter(LocalDateTime.now().minusMinutes(2))) {
                prices.put(cryptoName, cached.get().getPrice());
                continue;
            }

            PricePoint pricePoint = pricePointDaoService.findPriceAtCertainMomentByCryptoId(cryptoId, LocalDateTime.now());
            if (pricePoint.getTimestamp().isAfter(LocalDateTime.now().minusMinutes(3))) {
                prices.put(cryptoName, pricePoint.getPrice());
                continue;
            }

            if (response.has(cryptoName)) {
                BigDecimal price = response.get(cryptoName).get("usd").decimalValue();
                prices.put(cryptoName, price);
                pricePointCacheService.saveByCryptoIdAndPrice(cryptoId, price);
                pricePointDaoService.saveByCryptoIdAndPrice(cryptoId, price);
            }
        }
        return prices;
    }
}

