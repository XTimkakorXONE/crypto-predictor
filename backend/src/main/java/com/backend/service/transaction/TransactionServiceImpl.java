package com.backend.service.transaction;

import com.backend.dao.transaction.TransactionDao;
import com.backend.entity.Transaction;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.TransactionException;

import java.util.List;
import java.util.Optional;
@Component
public class TransactionServiceImpl implements TransactionService {
    private final TransactionDao transactionDao;

    @Inject
    public TransactionServiceImpl(TransactionDao transactionDao) {
        this.transactionDao = transactionDao;
    }

    @Override
    public List<Transaction> findByUserId(Long userId) {
        if (userId == null) {
            throw new TransactionException("UserId must not be null");
        }
        return transactionDao.findByUserId(userId);
    }

    @Override
    public List<Transaction> findByType(Transaction.TransationType type) {
        if (type == null) {
            throw new TransactionException("Transaction type must not be null");
        }
        return transactionDao.findByType(type);
    }

    @Override
    public List<Transaction> findByUserIdAndType(Long userId, Transaction.TransationType type) {
        if (userId == null || type == null) {
            throw new TransactionException("UserId and Transaction type must not be null");
        }
        return transactionDao.findByUserIdAndType(userId, type);
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        if (id == null) {
            throw new TransactionException("Transaction id must not be null");
        }
        return transactionDao.findById(id);
    }

    @Override
    public List<Transaction> findAll() {
        return transactionDao.findAll();
    }

    @Override
    public Transaction save(Transaction entity) {
        if (entity == null || entity.getUserId() == null || entity.getAmount() == null || entity.getType() == null) {
            throw new TransactionException("Transaction entity, userId, amount, and type must not be null");
        }
        return transactionDao.save(entity);
    }

    @Override
    public void update(Transaction entity) {
        if (entity == null || entity.getId() == null) {
            throw new TransactionException("Transaction and id must not be null");
        }
        transactionDao.update(entity);
    }

    @Override
    public boolean deleteById(Long id) {
        if (id == null) {
            throw new TransactionException("Transaction id must not be null");
        }
        return transactionDao.deleteById(id);
    }
}
