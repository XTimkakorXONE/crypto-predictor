package com.backend.dao.cashed_price;

import com.backend.dao.RsMapper;
import com.backend.entity.CachedPrice;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToCashedPriceMapper implements RsMapper<CachedPrice> {
    @Override
    public CachedPrice mapper(ResultSet rs) throws SQLException {
        return CachedPrice.builder()
                .cryptoId(rs.getLong("crypto_id"))
                .price(rs.getBigDecimal("price"))
                .timestamp(rs.getTimestamp("timestamp").toLocalDateTime()).
                build();
    }
}
