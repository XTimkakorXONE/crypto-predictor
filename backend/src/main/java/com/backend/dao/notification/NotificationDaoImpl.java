package com.backend.dao.notification;

import com.backend.entity.Notification;
import com.backend.util.database_connection.ConnectionFactory;
import com.backend.util.di.Component;
import com.backend.util.di.Inject;

import java.util.List;
import java.util.Optional;


@Component
public class NotificationDaoImpl implements NotificationDao{
    private final ConnectionFactory connectionFactory;

    @Inject
    public NotificationDaoImpl(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Notification> findByUserId(Long userId) {
        return List.of();
    }

    @Override
    public List<Notification> findUnreadByUserId(Long userId) {
        return List.of();
    }

    @Override
    public List<Notification> findReadByUserId(Long userId) {
        return List.of();
    }

    @Override
    public void markAsReadById(Long id) {

    }

    @Override
    public void markAsUnread(Long id) {

    }

    @Override
    public Optional<Notification> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public List<Notification> findAll() {
        return List.of();
    }

    @Override
    public Notification save(Notification entity) {
        return null;
    }

    @Override
    public void update(Notification entity) {

    }

    @Override
    public boolean deleteById(Long aLong) {
        return false;
    }
}
