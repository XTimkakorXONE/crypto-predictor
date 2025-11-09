package com.backend.mapper;

import com.backend.dto.BetClient;
import com.backend.dto.CryptoClient;
import com.backend.entity.Bet;
import com.backend.entity.Crypto;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class BetToUserBetMapper {
    public static BetClient toDto(Bet bet) {
        return BetClient.builder()
                .id(bet.getId())
                .userId(bet.getUserId())
                .cryptoId(bet.getCryptoId())
                .direction(bet.getDirection())
                .amount(bet.getAmount())
                .startPrice(bet.getStartPrice())
                .coefficient(bet.getCoefficient())
                .build();
    }
}

