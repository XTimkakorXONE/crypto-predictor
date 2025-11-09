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
public class Crypto {
    private Long id;
    private String name;
    private String symbol;
    private BigDecimal currentPrice;
    private String imageUrl;

    @Builder.Default
    private LocalDateTime addedAt = LocalDateTime.now();
}