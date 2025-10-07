package com.example.notifications.dto;

import com.example.notifications.domain.NotificationStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponseDto(
    UUID id,
    String recipient,
    String subject,
    String message,
    NotificationStatus status,
    LocalDateTime scheduledAt,
    LocalDateTime sentAt,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
