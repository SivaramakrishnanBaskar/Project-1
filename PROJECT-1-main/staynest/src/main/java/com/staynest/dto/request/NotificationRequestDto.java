package com.staynest.dto.request;

import com.staynest.enums.NotificationCategory;

public class NotificationRequestDto {
    private Integer userId;
    private String message;
    private NotificationCategory category;

    public NotificationRequestDto() {}

    public Integer getUserId() { return this.userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getMessage() { return this.message; }
    public void setMessage(String message) { this.message = message; }
    public NotificationCategory getCategory() { return this.category; }
    public void setCategory(NotificationCategory category) { this.category = category; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final NotificationRequestDto instance = new NotificationRequestDto();
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder message(String message) { instance.message = message; return this; }
        public Builder category(NotificationCategory category) { instance.category = category; return this; }
        public NotificationRequestDto build() { return instance; }
    }
}
