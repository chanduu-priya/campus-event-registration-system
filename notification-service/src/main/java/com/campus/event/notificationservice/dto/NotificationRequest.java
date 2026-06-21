package com.campus.event.notificationservice.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private String userId;
    private String message;
}
