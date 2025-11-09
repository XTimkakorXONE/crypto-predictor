package com.backend.entity;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Builder
public class CachedPrice {
    private Long id;
    private Long cryptoId;
    private BigDecimal price;
    private LocalDateTime timestamp;
}
