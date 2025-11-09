package com.backend.dao.crypto;

import com.backend.dao.RsMapper;
import com.backend.entity.Crypto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToCryptoMapper implements RsMapper<Crypto> {
    @Override
    public Crypto mapper(ResultSet rs) throws SQLException {
        return Crypto.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .symbol(rs.getString("symbol"))
                .currentPrice(rs.getBigDecimal("current_price"))
                .imageUrl(rs.getString("image_url"))
                .addedAt(rs.getTimestamp("added_at").toLocalDateTime())
                .build();
    }
}