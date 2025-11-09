package com.backend.service.price_point;

import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.util.Map;

public interface PricePointService {
    BigDecimal findCurrentPriceByCryptoIdAndCryptoName(Long cryptoId, String cryptoName);
    Map<String, BigDecimal> getCurrentPrices(Map<String, Long> mapCryptoNameAndCryptoId);
}
