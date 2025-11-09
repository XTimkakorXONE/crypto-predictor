package com.backend.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Favorite {
    private Long userId;
    private Long cryptoId;

    @Builder.Default
    private LocalDateTime addedAt = LocalDateTime.now();
}