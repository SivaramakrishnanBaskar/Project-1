package com.staynest.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "AuditLog")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AuditID")
    private Integer auditId;

    @Column(name = "UserID")
    private Integer userId;

    @Column(name = "Action", length = 50)
    private String action;

    @Column(name = "EntityType", length = 50)
    private String entityType;

    @CreationTimestamp
    @Column(name = "Timestamp", updatable = false)
    private LocalDateTime timestamp;

    public AuditLog() {}

    public Integer getAuditId() { return this.auditId; }
    public void setAuditId(Integer auditId) { this.auditId = auditId; }
    public Integer getUserId() { return this.userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getAction() { return this.action; }
    public void setAction(String action) { this.action = action; }
    public String getEntityType() { return this.entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
    public LocalDateTime getTimestamp() { return this.timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final AuditLog instance = new AuditLog();
        public Builder auditId(Integer auditId) { instance.auditId = auditId; return this; }
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder action(String action) { instance.action = action; return this; }
        public Builder entityType(String entityType) { instance.entityType = entityType; return this; }
        public Builder timestamp(LocalDateTime timestamp) { instance.timestamp = timestamp; return this; }
        public AuditLog build() { return instance; }
    }
}
