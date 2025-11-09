package com.backend.dao.transaction;

import com.backend.dao.RsMapper;
import com.backend.entity.Transaction;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToTransactionMapper implements RsMapper<Transaction> {
    @Override
    public Transaction mapper(ResultSet rs) throws SQLException {
        return Transaction.builder()
                .id(rs.getLong("id"))
                .userId(rs.getLong("user_id"))
                .type(Transaction.TransationType.valueOf(rs.getString("type")))
                .amount(rs.getBigDecimal("amount"))
                .createdAt(rs.getTimestamp("created_at").toLocalDateTime())
                .build();
    }
}
