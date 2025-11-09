package com.backend.dao.notification;

import com.backend.dao.CrudRepository;
import com.backend.entity.Notification;

import java.util.List;

public interface NotificationDao extends CrudRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);
    List<Notification> findUnreadByUserId(Long userId);
    List<Notification> findReadByUserId(Long userId);
    void markAsReadById(Long id);
    void markAsUnread(Long id);
}
