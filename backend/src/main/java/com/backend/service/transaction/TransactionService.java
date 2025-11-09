package com.backend.service.transaction;

import com.backend.entity.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionService {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByType(Transaction.TransationType type);
    List<Transaction> findByUserIdAndType(Long user_id, Transaction.TransationType type);
    Optional<Transaction> findById(Long id);
    List<Transaction> findAll();
    Transaction save(Transaction entity);
    void update(Transaction entity);
    boolean deleteById(Long id);
}
