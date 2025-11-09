package com.backend.service.bet;

import com.backend.dao.bet.BetDao;
import com.backend.dao.crypto.CryptoDao;
import com.backend.dao.price_point.PricePointDao;
import com.backend.dao.transaction.TransactionDao;
import com.backend.dao.user.UserDao;
import com.backend.dto.BetClient;
import com.backend.dto.BetHistory;
import com.backend.entity.Bet;
import com.backend.entity.Crypto;
import com.backend.entity.Transaction;
import com.backend.entity.User;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.BetException;
import com.backend.util.exception.UserException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Component
public class BetServiceImpl implements BetService {
    private final BetDao betDao;
    private final TransactionDao transactionDao;
    private final PricePointDao pricePointDao;
    private final UserDao userDao;
    private final CryptoDao cryptoDao;

    @Inject
    public BetServiceImpl(BetDao betDao, TransactionDao transactionDao, PricePointDao pricePointDao, UserDao userDao, CryptoDao cryptoDao) {
        this.betDao = betDao;
        this.transactionDao = transactionDao;
        this.pricePointDao = pricePointDao;
        this.userDao = userDao;
        this.cryptoDao = cryptoDao;
    }

    @Override
    public List<Bet> findByUserId(Long userId) {
        if (userId == null) {
            throw new BetException("User id cannot be null");
        }
        return betDao.findByUserId(userId);
    }

    @Override
    public List<Bet> findByUserIdAndStatus(Long userId, Bet.BetStatus status) {
        if (userId == null || status == null) {
            throw new BetException("User id and status cannot be null");
        }
        return betDao.findByUserIdAndStatus(userId, status);
    }

    @Override
    public List<Bet> findBetsByStatus(Bet.BetStatus status) {
        if (status == null) {
            throw new BetException("Status cannot be null");
        }
        return betDao.findBetsByStatus(status);
    }

    @Override
    public void updateBetResult(Long betId, BigDecimal endPrice, Bet.BetStatus status) {
        if (betId == null || endPrice == null || status == null) {
            throw new BetException("Bet id, end price, and status not null");
        }
        Bet bet = betDao.findById(betId)
                .orElseThrow(() -> new BetException("Bet not found with id " + betId));
            bet.setEndPrice(endPrice);
            bet.setStatus(status);
            betDao.update(bet);

            boolean won = false;
            if (bet.getDirection() == true && endPrice.compareTo(bet.getStartPrice()) > 0) {
                won = true;
            } else if (bet.getDirection() == false && endPrice.compareTo(bet.getStartPrice()) < 0) {
                won = true;
            }
            bet.setStatus(won ? Bet.BetStatus.WON : Bet.BetStatus.LOST);
            betDao.update(bet);
            BigDecimal jackpot = bet.getAmount().multiply(bet.getCoefficient());
            User user = userDao.findById(bet.getUserId())
                    .orElseThrow(() ->  new UserException("User with id " + bet.getUserId() + " not found"));
            if (won) {
                user.setBalance(user.getBalance().add(jackpot));

                user.setRating(user.getRating() + Math.abs(Math.round((float) jackpot.longValue() /561)));
                userDao.update(user);
            } else {
                user.setBalance(user.getBalance().subtract(jackpot));
                user.setRating(user.getRating() - Math.abs(Math.round((float) jackpot.longValue() /561)));
                userDao.update(user);
            }
    }

    @Override
    public List<Bet> findRecentBetsByUserId(Long userId, int limit) {
        if (userId == null || limit <= 0) {
            throw new BetException("User id must not be null and limit must be positive");
        }
        return betDao.findRecentBetsByUserId(userId, limit);
    }

    @Override
    public int countWonBetsByUserId(Long userId) {
        if (userId == null) {
            throw new BetException("User id cannot be null");
        }
        return betDao.countBetsByUserIdAndStatus(userId, Bet.BetStatus.WON);
    }

    @Override
    public int countLostBetsByUserId(Long userId) {
        if (userId == null) {
            throw new BetException("User id cannot be null");
        }
        return betDao.countBetsByUserIdAndStatus(userId, Bet.BetStatus.LOST);
    }

    @Override
    public BigDecimal findAmountWonByUserId(Long userId) {
        if (userId == null) {
            throw new BetException("User id cannot be null");
        }
        return betDao.findAmountByUserIdAndStatus(userId, Bet.BetStatus.WON);
    }

    @Override
    public BigDecimal findAmountLostByUserId(Long userId) {
        if (userId == null) {
            throw new BetException("User id cannot be null");
        }
        return betDao.findAmountByUserIdAndStatus(userId, Bet.BetStatus.LOST);
    }

    @Override
    public Bet findById(Long id) {
        if (id == null) {
            throw new BetException("id cannot be null");
        }
        return betDao.findById(id)
                .orElseThrow(() -> new BetException("Bet not found with id " + id));
    }

    @Override
    public List<Bet> findAll() {
        return betDao.findAll();
    }

    @Override
    public Bet.BetStatus save(BetClient bet) {
        if (bet == null || bet.getUserId() == null || bet.getCryptoId() == null) {
            throw new BetException("Invalid bet data");
        }

        User user  = userDao.findById(bet.getUserId())
                .orElseThrow(() -> new UserException("User with id: " +  bet.getUserId() + " not found"));

        if (user.getBalance().compareTo(bet.getAmount()) < 0) {
            return Bet.BetStatus.CANCELLED;
        }

        userDao.updateBalance(user.getId(), user.getBalance().subtract(bet.getAmount()));

        transactionDao.save(Transaction.builder()
                .type(Transaction.TransationType.BET)
                .userId(user.getId())
                .amount(bet.getAmount().negate())
                .build());

        betDao.save(Bet.builder()
                .userId(bet.getUserId())
                .cryptoId(bet.getCryptoId())
                .direction(bet.getDirection())
                .startPrice(bet.getStartPrice())
                .amount(bet.getAmount())
                .coefficient(bet.getCoefficient())
                .status(Bet.BetStatus.ACCEPTED)
                .resolvedAt(LocalDateTime.now().plusMinutes(10))
                .build()
        );
        return Bet.BetStatus.ACCEPTED;
    }

    @Override
    public List<Crypto> findTop10PopularCrypto() {
        return betDao.findTop10CryptoIdsByBetCount();
    }

    @Override
    public List<BetHistory> findHistoryBetsByUserId(Long userId) {
        if (userId == null) {
            throw new RuntimeException("Invalidate user id findHistoryBetsByUserId");
        }
        List<BetHistory> bet = betDao.findHistoryBetsByCryptoId(userId);
        return bet;
    }
}
