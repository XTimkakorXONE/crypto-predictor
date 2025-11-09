package com.backend.service.crypto;

import com.backend.dto.CryptoClient;
import com.backend.entity.Crypto;

import java.util.List;

public interface CryptoService {
    Crypto findByName(String name);
    List<Crypto> findTop10ByCurrentPrice();
    void updateCurrentPrice(Long cryptoId, java.math.BigDecimal newPrice);
    List<Crypto> findByNameOrSymbol(String query);
    Crypto findById(Long id);
    List<Crypto> findAll();
    Crypto save(Crypto entity);
    void update(Crypto cryptoCurrency);
    boolean deleteById(Long id);
    List<CryptoClient> findFavoritesCryptoByUserId(Long userId);
}
