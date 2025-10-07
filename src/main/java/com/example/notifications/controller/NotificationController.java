package com.example.notifications.controller;

import com.example.notifications.dto.*;
import com.example.notifications.service.NotificationService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NotificationResponseDto> create(@RequestBody CreateNotificationDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificationResponseDto> update(@PathVariable UUID id, @RequestBody UpdateNotificationDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }
}
