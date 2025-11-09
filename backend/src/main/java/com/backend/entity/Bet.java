package com.backend.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bet {
    private Long id;
    private Long userId;
    private Long cryptoId;
    private Boolean direction;
    private BigDecimal startPrice;
    private BigDecimal endPrice;
    private BigDecimal amount;

    @Builder.Default
    private BigDecimal coefficient = new BigDecimal("2");

    @Builder.Default
    private BetStatus status = BetStatus.ACCEPTED;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime resolvedAt;

    public enum BetStatus {
        ACCEPTED, WON, LOST, CANCELLED
    }

}