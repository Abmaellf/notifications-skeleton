package com.example.notifications.dto;

import java.time.LocalDateTime;

public record CreateNotificationDto(
    String recipient,
    String subject,
    String message,
    LocalDateTime scheduledAt
) {}
