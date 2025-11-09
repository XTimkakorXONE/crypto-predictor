package com.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BetHistory {
        private Long betId;
        private Long cryptoId;
        private String cryptoName;
        private String cryptoSymbol;
        private BigDecimal amount;
        private BigDecimal coefficient;
        private LocalDateTime createdAt;
        private LocalDateTime resolvedAt;
        private BigDecimal jackpot;
    }
