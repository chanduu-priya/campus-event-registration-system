package com.campus.event.notificationservice.controller;

import com.campus.event.notificationservice.dto.NotificationRequest;
import com.campus.event.notificationservice.entity.Notification;
import com.campus.event.notificationservice.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
        service.sendNotification(request);
        return ResponseEntity.ok("Notification dispatched asynchronously");
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getUserNotifications(
            @RequestHeader(value = "loggedInUser", required = false) String user) {
        return ResponseEntity.ok(service.getUserNotifications(user));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<String> markAsRead(@PathVariable Long id) {
        service.markAsRead(id);
        return ResponseEntity.ok("Notification marked as read");
    }
}
