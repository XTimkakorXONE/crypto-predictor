package com.backend.dao.alert;

import com.backend.dao.CrudRepository;
import com.backend.entity.Alert;

import java.math.BigDecimal;
import java.util.List;

public interface AlertDao extends CrudRepository<Alert, Long> {
    List<Alert> findByUserId(Long userId);
    List<Alert> findByCryptoId(Long cryptoId);
    List<Alert> findByActive();
    List<Alert> findByConditionAndUserId();
    void updateAlertByPrice(Long id, BigDecimal newPrice);
    List<Alert> findByPrice(BigDecimal price);
    List<Alert> findAlertsToTrigger(java.math.BigDecimal currentPrice, Integer cryptoId);
}
