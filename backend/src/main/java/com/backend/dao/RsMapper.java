package com.backend.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface RsMapper<D> {
    D mapper(ResultSet rs) throws SQLException;
}
