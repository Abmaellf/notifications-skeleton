package com.example.notifications.dto;

import java.time.LocalDateTime;

public record UpdateNotificationDto(
    String subject,
    String message,
    LocalDateTime scheduledAt
) {}
