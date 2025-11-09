package com.backend.service.crypto;

import com.backend.dao.crypto.CryptoDao;
import com.backend.dao.favorite.FavoriteDao;
import com.backend.dto.CryptoClient;
import com.backend.entity.Crypto;
import com.backend.entity.Favorite;
import com.backend.mapper.CryptoToCryptoClientMapper;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.backend.util.exception.CryptoCurrencyException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CryptoServiceImpl implements CryptoService {
    private final CryptoDao cryptoDao;
    private final FavoriteDao favoriteDao;

    @Inject
    public CryptoServiceImpl(CryptoDao cryptoDao, FavoriteDao favoriteDao) {
        this.cryptoDao = cryptoDao;
        this.favoriteDao = favoriteDao;
    }

    @Override
    public Crypto findByName(String name) {
        if (name == null || name.isBlank()) {
            throw new CryptoCurrencyException("Crypto name must not be null or blank (findByName)");
        }

        return cryptoDao.findByName(name)
                .orElseThrow(() -> new CryptoCurrencyException("Crypto not found with name: " + name));
    }

    @Override
    public List<Crypto> findTop10ByCurrentPrice() {
        List<Crypto> cryptos = cryptoDao.findTop10ByCurrentPrice();
        if (cryptos.isEmpty()) {
            throw new CryptoCurrencyException("No cryptocurrencies found (findTop10ByCurrentPrice)");
        }
        return cryptos;
    }

    @Override
    public void updateCurrentPrice(Long cryptoId, BigDecimal newPrice) {
        if (cryptoId == null || newPrice == null) {
            throw new CryptoCurrencyException("Crypto id and price must not be null (updateCurrentPrice)");
        }

        Crypto crypto = cryptoDao.findById(Long.valueOf(cryptoId))
                .orElseThrow(() -> new CryptoCurrencyException("Crypto not found with id " + cryptoId));

        crypto.setCurrentPrice(newPrice);
        cryptoDao.update(crypto);
    }

    @Override
    public List<Crypto> findByNameOrSymbol(String query) {
        if (query == null || query.isBlank()) {
            throw new CryptoCurrencyException("Query must not be null or blank (findByNameOrSymbol)");
        }

        List<Crypto> results = cryptoDao.findByNameOrSymbol(query);
        if (results.isEmpty()) {
            throw new CryptoCurrencyException("No results found for query: " + query);
        }

        return results;
    }

    @Override
    public Crypto findById(Long id) {
        if (id == null) {
            throw new CryptoCurrencyException("Crypto id must not be null (findById)");
        }

        return cryptoDao.findById(id)
                .orElseThrow(() -> new CryptoCurrencyException("Crypto not found with id " + id));
    }

    @Override
    public List<Crypto> findAll() {
        List<Crypto> cryptos = cryptoDao.findAll();
        if (cryptos.isEmpty()) {
            throw new CryptoCurrencyException("No cryptocurrencies found (findAll)");
        }
        return cryptos;
    }

    @Override
    public Crypto save(Crypto crypto) {
        if (crypto == null) {
            throw new CryptoCurrencyException("Crypto entity must not be null (save)");
        }

        cryptoDao.findByName(crypto.getName())
                .ifPresent(c -> {
            throw new CryptoCurrencyException("Crypto with name already exists: " + crypto.getName());
        });

        return cryptoDao.save(crypto);
    }

    @Override
    public void update(Crypto cryptoCurrency) {
        if (cryptoCurrency == null || cryptoCurrency.getId() == null) {
            throw new CryptoCurrencyException("Crypto or id must not be null (update)");
        }

        cryptoDao.findById(cryptoCurrency.getId())
                .orElseThrow(() -> new CryptoCurrencyException("Crypto not found with id " + cryptoCurrency.getId()));
        cryptoDao.update(cryptoCurrency);
    }

    @Override
    public boolean deleteById(Long id) {
        if (id == null) {
            throw new CryptoCurrencyException("Crypto id must not be null (deleteById)");
        }

        cryptoDao.findById(id)
                .orElseThrow(() -> new CryptoCurrencyException("Crypto not found with id " + id));

        return cryptoDao.deleteById(id);
    }

    @Override
    public List<CryptoClient> findFavoritesCryptoByUserId(Long userId) {
        List<Crypto> favoritesCrypto = cryptoDao.findFavoriteCryptosByUserId(userId);
        return favoritesCrypto.stream()
                .map(CryptoToCryptoClientMapper::toDto)
                .collect(Collectors.toList());

    }
}
