package com.staynest.entity;

import com.staynest.enums.NotificationCategory;
import com.staynest.enums.NotificationStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "Notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NotificationID")
    private Integer notificationId;

    @Column(name = "UserID")
    private Integer userId;

    @Column(name = "Message", columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "Category")
    private NotificationCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private NotificationStatus status;

    @CreationTimestamp
    @Column(name = "CreatedDate", updatable = false)
    private LocalDateTime createdDate;

    public Notification() {}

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
        private final Notification instance = new Notification();
        public Builder notificationId(Integer notificationId) { instance.notificationId = notificationId; return this; }
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder message(String message) { instance.message = message; return this; }
        public Builder category(NotificationCategory category) { instance.category = category; return this; }
        public Builder status(NotificationStatus status) { instance.status = status; return this; }
        public Builder createdDate(LocalDateTime createdDate) { instance.createdDate = createdDate; return this; }
        public Notification build() { return instance; }
    }
}
