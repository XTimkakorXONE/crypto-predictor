package com.backend.service.price_point.price_point_API;

import com.backend.util.di.Component;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class PricePointApiServiceImpl implements PricePointApiService {
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final String BASE_URL = "https://api.coingecko.com/api/v3";

    @Override
    public BigDecimal findCurrentPriceByCryptoName(String cryptoName) {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/simple/price?ids=" + cryptoName + "&vs_currencies=usd"))
                    .header("Accept", "application/json")
                    .build();

            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (httpResponse.statusCode() == 200) {
                JsonNode responseJson = objectMapper.readTree(httpResponse.body());
                return responseJson.get(cryptoName).get("usd").decimalValue();
            } else {
                throw new RuntimeException("Failed to fetch price: status " + httpResponse.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public JsonNode getCurrentPrices(Map<String, Long> symbolToCryptoId) {
        String ids = String.join(",", symbolToCryptoId.keySet());
        String uri = BASE_URL + "/simple/price?ids=" + ids + "&vs_currencies=usd";

        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readTree(httpResponse.body());
    } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}