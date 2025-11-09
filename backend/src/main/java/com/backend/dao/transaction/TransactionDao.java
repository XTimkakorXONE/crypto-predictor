package com.backend.dao.transaction;

import com.backend.dao.CrudRepository;
import com.backend.entity.Transaction;

import java.util.List;

public interface TransactionDao extends CrudRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByType(Transaction.TransationType type);
    List<Transaction> findByUserIdAndType(Long user_id, Transaction.TransationType type);
}
