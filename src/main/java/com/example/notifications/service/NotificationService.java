package com.example.notifications.service;

import com.example.notifications.domain.Notification;
import com.example.notifications.domain.NotificationStatus;
import com.example.notifications.dto.*;
import com.example.notifications.event.NotificationUpdatedEvent;
import com.example.notifications.exception.ResourceNotFoundException;
import com.example.notifications.repository.NotificationRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository repository;
    private final ApplicationEventPublisher publisher;

    public NotificationService(NotificationRepository repository, ApplicationEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @Transactional
    public NotificationResponseDto create(CreateNotificationDto dto) {
        Notification n = new Notification();
        n.setRecipient(dto.recipient());
        n.setSubject(dto.subject());
        n.setMessage(dto.message());
        n.setScheduledAt(dto.scheduledAt());
        repository.save(n);
        return toDto(n);
    }

    @Transactional
    public NotificationResponseDto update(UUID id, UpdateNotificationDto dto) {
        Notification n = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found: " + id));
        n.setSubject(dto.subject());
        n.setMessage(dto.message());
        n.setScheduledAt(dto.scheduledAt());
        n.setStatus(NotificationStatus.SCHEDULED);

        repository.save(n);
        publisher.publishEvent(new NotificationUpdatedEvent(n.getId()));

        return toDto(n);
    }

    private NotificationResponseDto toDto(Notification n) {
        return new NotificationResponseDto(
                n.getId(),
                n.getRecipient(),
                n.getSubject(),
                n.getMessage(),
                n.getStatus(),
                n.getScheduledAt(),
                n.getSentAt(),
                n.getCreatedAt(),
                n.getUpdatedAt()
        );
    }
}
