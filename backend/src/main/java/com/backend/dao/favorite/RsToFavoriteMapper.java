package com.backend.dao.favorite;

import com.backend.dao.RsMapper;
import com.backend.entity.Favorite;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToFavoriteMapper implements RsMapper<Favorite> {
    @Override
    public Favorite mapper(ResultSet rs) throws SQLException {
        return Favorite.builder()
                .userId(rs.getLong("user_id"))
                .cryptoId(rs.getLong("crypto_id"))
                .addedAt(rs.getTimestamp("added_at").toLocalDateTime())
                .build();
    }
}
