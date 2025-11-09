package com.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CryptoClient {
    private Long id;
    private String name;
    private String symbol;
    private BigDecimal currentPrice;
    private String imageUrl;
}
