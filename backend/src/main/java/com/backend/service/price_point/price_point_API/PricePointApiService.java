package com.backend.service.price_point.price_point_API;

import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.util.Map;

public interface PricePointApiService {
    BigDecimal findCurrentPriceByCryptoName( String cryptoName);
    JsonNode getCurrentPrices(Map<String, Long> symbolToCryptoId);
}
