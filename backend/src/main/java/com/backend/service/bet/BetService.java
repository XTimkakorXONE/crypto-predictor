package com.backend.service.bet;

import com.backend.dto.BetClient;
import com.backend.dto.BetHistory;
import com.backend.entity.Bet;
import com.backend.entity.Crypto;

import java.math.BigDecimal;
import java.util.List;

public interface BetService {
    List<Bet> findByUserId(Long userId);
    List<Bet> findByUserIdAndStatus(Long userId, Bet.BetStatus status);
    List<Bet> findBetsByStatus(Bet.BetStatus status);
    void updateBetResult(Long betId, BigDecimal endPrice, Bet.BetStatus status);
    List<Bet> findRecentBetsByUserId(Long userId, int limit);
    int countWonBetsByUserId(Long userId);
    int countLostBetsByUserId(Long userId);
    BigDecimal findAmountWonByUserId(Long userId);
    BigDecimal findAmountLostByUserId(Long userId);
    Bet findById(Long id);
    List<Bet> findAll();
    Bet.BetStatus save(BetClient bet);
//    boolean deleteById(Long id);  посмотрим
    List<Crypto> findTop10PopularCrypto();
    List<BetHistory> findHistoryBetsByUserId(Long userId);
}
