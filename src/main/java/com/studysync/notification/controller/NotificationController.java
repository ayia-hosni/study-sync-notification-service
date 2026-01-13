package com.studysync.notification.controller;

import com.studysync.notification.dto.EventRequest;
import com.studysync.notification.dto.NotificationResponse;
import com.studysync.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Tag(name = "Notification API", description = "Endpoints for managing notifications and events")
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/events")
    @Operation(summary = "Receive and process a new event from other backends")
    public ResponseEntity<NotificationResponse> receiveEvent(@RequestBody EventRequest request) {
        return ResponseEntity.ok(notificationService.handleEvent(request));
    }

    @GetMapping("/notifications/{userId}")
    @Operation(summary = "Fetch all notifications for a specific user")
    public ResponseEntity<List<NotificationResponse>> getNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getNotificationsForUser(userId));
    }

    @PatchMapping("/notifications/{id}/mark-as-read")
    @Operation(summary = "Mark a specific notification as read")
    public ResponseEntity<Void> markAsRead(@PathVariable UUID id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok().build();
    }
}
