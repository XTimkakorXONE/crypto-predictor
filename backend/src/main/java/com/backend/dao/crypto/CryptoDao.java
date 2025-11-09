package com.backend.dao.crypto;

import com.backend.dao.CrudRepository;
import com.backend.entity.Crypto;

import java.util.List;
import java.util.Optional;

public interface CryptoDao extends CrudRepository<Crypto, Long> {
    Optional<Crypto> findByName(String name);
    List<Crypto> findTop10ByCurrentPrice();

    void updateCurrentPrice(Integer cryptoId, java.math.BigDecimal newPrice);
    List<Crypto> findByNameOrSymbol(String query);
    List<Crypto> findFavoriteCryptosByUserId(Long userId);
}
