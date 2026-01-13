package com.studysync.notification.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class NotificationResponse {
    private UUID id;
    private String eventType;
    private Long senderId;
    private Long receiverId;
    private Long postId;
    private String message;
    private LocalDateTime createdAt;
    private boolean read;
}
