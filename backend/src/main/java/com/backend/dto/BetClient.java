package com.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Builder
@Data
public class BetClient {
    private Long id;
    private Long userId;
    private Long cryptoId;
    private Boolean direction;
    private BigDecimal startPrice;
    private BigDecimal amount;

    @Builder.Default
    private BigDecimal coefficient = new BigDecimal("2");

}
