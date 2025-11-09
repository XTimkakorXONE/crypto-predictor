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
public class PricePoint {
    private Long id;
    private Long cryptoId;
    private BigDecimal price;

    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}