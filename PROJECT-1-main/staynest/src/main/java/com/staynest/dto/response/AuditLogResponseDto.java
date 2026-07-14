package com.staynest.dto.response;

import java.time.LocalDateTime;

public class AuditLogResponseDto {
    private Integer auditId;
    private Integer userId;
    private String action;
    private String entityType;
    private LocalDateTime timestamp;

    public AuditLogResponseDto() {}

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
        private final AuditLogResponseDto instance = new AuditLogResponseDto();
        public Builder auditId(Integer auditId) { instance.auditId = auditId; return this; }
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder action(String action) { instance.action = action; return this; }
        public Builder entityType(String entityType) { instance.entityType = entityType; return this; }
        public Builder timestamp(LocalDateTime timestamp) { instance.timestamp = timestamp; return this; }
        public AuditLogResponseDto build() { return instance; }
    }
}
