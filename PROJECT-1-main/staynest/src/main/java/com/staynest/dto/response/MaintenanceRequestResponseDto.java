package com.staynest.dto.response;

import com.staynest.enums.MaintenancePriority;
import com.staynest.enums.MaintenanceStatus;
import java.time.LocalDate;

public class MaintenanceRequestResponseDto {
    private Integer requestId;
    private Integer roomId;
    private Integer reportedBy;
    private String issueDescription;
    private MaintenancePriority priority;
    private MaintenanceStatus status;
    private LocalDate raisedDate;
    private LocalDate resolvedDate;

    public MaintenanceRequestResponseDto() {}

    public Integer getRequestId() { return this.requestId; }
    public void setRequestId(Integer requestId) { this.requestId = requestId; }
    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public Integer getReportedBy() { return this.reportedBy; }
    public void setReportedBy(Integer reportedBy) { this.reportedBy = reportedBy; }
    public String getIssueDescription() { return this.issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }
    public MaintenancePriority getPriority() { return this.priority; }
    public void setPriority(MaintenancePriority priority) { this.priority = priority; }
    public MaintenanceStatus getStatus() { return this.status; }
    public void setStatus(MaintenanceStatus status) { this.status = status; }
    public LocalDate getRaisedDate() { return this.raisedDate; }
    public void setRaisedDate(LocalDate raisedDate) { this.raisedDate = raisedDate; }
    public LocalDate getResolvedDate() { return this.resolvedDate; }
    public void setResolvedDate(LocalDate resolvedDate) { this.resolvedDate = resolvedDate; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MaintenanceRequestResponseDto instance = new MaintenanceRequestResponseDto();
        public Builder requestId(Integer requestId) { instance.requestId = requestId; return this; }
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder reportedBy(Integer reportedBy) { instance.reportedBy = reportedBy; return this; }
        public Builder issueDescription(String issueDescription) { instance.issueDescription = issueDescription; return this; }
        public Builder priority(MaintenancePriority priority) { instance.priority = priority; return this; }
        public Builder status(MaintenanceStatus status) { instance.status = status; return this; }
        public Builder raisedDate(LocalDate raisedDate) { instance.raisedDate = raisedDate; return this; }
        public Builder resolvedDate(LocalDate resolvedDate) { instance.resolvedDate = resolvedDate; return this; }
        public MaintenanceRequestResponseDto build() { return instance; }
    }
}
