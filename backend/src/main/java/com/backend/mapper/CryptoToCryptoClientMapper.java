package com.backend.mapper;

import com.backend.dto.CryptoClient;
import com.backend.dto.UserClient;
import com.backend.entity.Crypto;
import com.backend.entity.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CryptoToCryptoClientMapper {
    public static CryptoClient toDto(Crypto crypto) {
        return CryptoClient.builder()
                .id(crypto.getId())
                .name(crypto.getName())
                .symbol(crypto.getSymbol())
                .currentPrice(crypto.getCurrentPrice())
                .imageUrl(crypto.getImageUrl())
                .build();
    }
}
