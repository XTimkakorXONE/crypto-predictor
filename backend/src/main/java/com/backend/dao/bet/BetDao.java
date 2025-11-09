package com.backend.dao.bet;

import com.backend.dao.CrudRepository;
import com.backend.dto.BetHistory;
import com.backend.entity.Bet;
import com.backend.entity.Crypto;

import java.math.BigDecimal;
import java.util.List;

public interface BetDao extends CrudRepository<Bet, Long> {
    List<Bet> findByUserId(Long userId);
    List<Bet> findByUserIdAndStatus(Long userId, Bet.BetStatus status);
    List<Bet> findBetsByStatus(Bet.BetStatus status);
    void updateBetResultAndUserBalance(Long betId, BigDecimal endPrice, Bet.BetStatus status);
    List<Bet> findRecentBetsByUserId(Long userId, int limit);
    Integer countBetsByUserIdAndStatus(Long userId, Bet.BetStatus status);
    BigDecimal findAmountByUserIdAndStatus(Long userId, Bet.BetStatus status);
    List<Crypto> findTop10CryptoIdsByBetCount();
    List<BetHistory> findHistoryBetsByCryptoId(Long CryptoId);
}
