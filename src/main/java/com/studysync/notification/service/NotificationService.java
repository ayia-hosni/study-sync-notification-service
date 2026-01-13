package com.studysync.notification.service;

import com.studysync.notification.dto.EventRequest;
import com.studysync.notification.dto.NotificationResponse;
import com.studysync.notification.entity.Notification;
import com.studysync.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;

    @Transactional
    public NotificationResponse handleEvent(EventRequest request) {
        String message = generateMessage(request);
        
        Notification notification = Notification.builder()
                .eventType(request.getEventType())
                .senderId(request.getUserId())
                .receiverId(request.getTargetUserId())
                .postId(request.getPostId())
                .message(message)
                .build();
        
        Notification saved = repository.save(notification);
        return mapToResponse(saved);
    }

    public List<NotificationResponse> getNotificationsForUser(Long userId) {
        return repository.findByReceiverIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void markAsRead(UUID id) {
        Notification notification = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        notification.setRead(true);
        repository.save(notification);
    }

    private String generateMessage(EventRequest request) {
        return switch (request.getEventType().toLowerCase()) {
            case "like" -> String.format("User %d liked your post %d", request.getUserId(), request.getPostId());
            case "comment" -> String.format("User %d commented on your post %d", request.getUserId(), request.getPostId());
            case "follow" -> String.format("User %d started following you", request.getUserId());
            default -> String.format("New event from User %d: %s", request.getUserId(), request.getEventType());
        };
    }

    private NotificationResponse mapToResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .eventType(n.getEventType())
                .senderId(n.getSenderId())
                .receiverId(n.getReceiverId())
                .postId(n.getPostId())
                .message(n.getMessage())
                .createdAt(n.getCreatedAt())
                .read(n.isRead())
                .build();
    }
}
