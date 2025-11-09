package com.backend.dao.price_point;

import com.backend.dao.RsMapper;
import com.backend.entity.PricePoint;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PricePointMapper implements RsMapper<PricePoint> {
    @Override
    public PricePoint mapper(ResultSet rs) throws SQLException {
        return PricePoint
                .builder()
                .id(rs.getLong("id"))
                .cryptoId(rs.getLong("crypto_id"))
                .price(rs.getBigDecimal("price"))
                .timestamp(rs.getTimestamp("timestamp").toLocalDateTime())
                .build();
    }
}
