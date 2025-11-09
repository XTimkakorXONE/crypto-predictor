package com.backend.dao.alert;

import com.backend.entity.Alert;
import com.backend.util.database_connection.ConnectionFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class AlertDaoImpl implements AlertDao{
    private final ConnectionFactory connectionFactory;

    public AlertDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Alert> findByUserId(Long userId) {
        return List.of();
    }

    @Override
    public List<Alert> findByCryptoId(Long cryptoId) {
        return List.of();
    }

    @Override
    public List<Alert> findByActive() {
        return List.of();
    }

    @Override
    public List<Alert> findByConditionAndUserId() {
        return List.of();
    }

    @Override
    public void updateAlertByPrice(Long id, BigDecimal newPrice) {

    }

    @Override
    public List<Alert> findByPrice(BigDecimal price) {
        return List.of();
    }

    @Override
    public List<Alert> findAlertsToTrigger(BigDecimal currentPrice, Integer cryptoId) {
        return List.of();
    }

    @Override
    public Optional<Alert> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public List<Alert> findAll() {
        return List.of();
    }

    @Override
    public Alert save(Alert entity) {
        return null;
    }

    @Override
    public void update(Alert entity) {

    }

    @Override
    public boolean deleteById(Long aLong) {
        return false;
    }


}
