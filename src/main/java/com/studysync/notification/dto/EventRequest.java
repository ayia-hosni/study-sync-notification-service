package com.studysync.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {
    private String eventType;
    private Long userId;        // The sender
    private Long targetUserId;  // The receiver
    private Long postId;        // Optional
}
