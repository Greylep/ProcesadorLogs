package org.example.modelos;

import lombok.Data;

@Data
public class UserEvent {
    private String timestamp;
    private String appName;
    private String eventType;
    private String userId;
    private String sessionId;
    private String eventData;
}
