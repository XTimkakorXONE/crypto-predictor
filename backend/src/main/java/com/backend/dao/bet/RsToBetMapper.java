package com.backend.dao.bet;

import com.backend.dao.RsMapper;
import com.backend.entity.Bet;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToBetMapper implements RsMapper<Bet> {
    @Override
    public Bet mapper(ResultSet rs) throws SQLException {
        return Bet.builder()
                .id(rs.getLong("id"))
                .userId(rs.getLong("user_id"))
                .cryptoId(rs.getLong("crypto_id"))
                .direction(rs.getBoolean("direction"))
                .startPrice(rs.getBigDecimal("start_price"))
                .endPrice(rs.getBigDecimal("end_price"))
                .amount(rs.getBigDecimal("ammount"))
                .coefficient(rs.getBigDecimal("coefficient"))
                .status(Bet.BetStatus.valueOf(rs.getString("status")))
                .createdAt(rs.getTimestamp("created_at").toLocalDateTime())
                .resolvedAt(rs.getTimestamp("resolved_at").toLocalDateTime())
                .build();
    }
}
