package com.backend.dao.user;

import com.backend.dao.RsMapper;
import com.backend.entity.User;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RsToUserMapper implements RsMapper {
    @Override
    public  User mapper(ResultSet rs) throws SQLException {
        return User.builder()
                .id(rs.getLong("id"))
                .username(rs.getString("username"))
                .email(rs.getString("email"))
                .passwordHash(rs.getString("password_hash"))
                .balance(rs.getBigDecimal("balance"))
                .createdAt(rs.getTimestamp("created_at").toLocalDateTime())
                .build();
    }
}
