package com.campus.event.notificationservice.service;

import com.campus.event.notificationservice.dto.NotificationRequest;
import com.campus.event.notificationservice.entity.Notification;
import com.campus.event.notificationservice.repository.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class NotificationService {

    @Autowired
    private NotificationRepository repository;

    @Async
    public void sendNotification(NotificationRequest request) {
        log.info("Processing notification for user: {}", request.getUserId());
        Notification notification = new Notification();
        notification.setUserId(request.getUserId());
        notification.setMessage(request.getMessage());
        notification.setSentAt(LocalDateTime.now());
        notification.setIsRead(false);
        
        repository.save(notification);
        
        log.info("Notification saved successfully for user: {}", request.getUserId());
        log.info("Sending email to {}: {}", request.getUserId(), request.getMessage());
    }

    public List<Notification> getUserNotifications(String userId) {
        return repository.findByUserIdOrderBySentAtDesc(userId);
    }

    public void markAsRead(Long id) {
        repository.findById(id).ifPresent(n -> {
            n.setIsRead(true);
            repository.save(n);
        });
    }
}
