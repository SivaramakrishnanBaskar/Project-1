package com.staynest.dto.response;

import com.staynest.enums.NotificationCategory;
import com.staynest.enums.NotificationStatus;
import java.time.LocalDateTime;

public class NotificationResponseDto {
    private Integer notificationId;
    private Integer userId;
    private String message;
    private NotificationCategory category;
    private NotificationStatus status;
    private LocalDateTime createdDate;

    public NotificationResponseDto() {}

    public Integer getNotificationId() { return this.notificationId; }
    public void setNotificationId(Integer notificationId) { this.notificationId = notificationId; }
    public Integer getUserId() { return this.userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getMessage() { return this.message; }
    public void setMessage(String message) { this.message = message; }
    public NotificationCategory getCategory() { return this.category; }
    public void setCategory(NotificationCategory category) { this.category = category; }
    public NotificationStatus getStatus() { return this.status; }
    public void setStatus(NotificationStatus status) { this.status = status; }
    public LocalDateTime getCreatedDate() { return this.createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final NotificationResponseDto instance = new NotificationResponseDto();
        public Builder notificationId(Integer notificationId) { instance.notificationId = notificationId; return this; }
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder message(String message) { instance.message = message; return this; }
        public Builder category(NotificationCategory category) { instance.category = category; return this; }
        public Builder status(NotificationStatus status) { instance.status = status; return this; }
        public Builder createdDate(LocalDateTime createdDate) { instance.createdDate = createdDate; return this; }
        public NotificationResponseDto build() { return instance; }
    }
}
