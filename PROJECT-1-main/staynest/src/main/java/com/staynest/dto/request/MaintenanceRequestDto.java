package com.staynest.dto.request;

import com.staynest.enums.MaintenancePriority;

public class MaintenanceRequestDto {
    private Integer roomId;
    private Integer reportedBy;
    private String issueDescription;
    private MaintenancePriority priority;

    public MaintenanceRequestDto() {}

    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public Integer getReportedBy() { return this.reportedBy; }
    public void setReportedBy(Integer reportedBy) { this.reportedBy = reportedBy; }
    public String getIssueDescription() { return this.issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }
    public MaintenancePriority getPriority() { return this.priority; }
    public void setPriority(MaintenancePriority priority) { this.priority = priority; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MaintenanceRequestDto instance = new MaintenanceRequestDto();
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder reportedBy(Integer reportedBy) { instance.reportedBy = reportedBy; return this; }
        public Builder issueDescription(String issueDescription) { instance.issueDescription = issueDescription; return this; }
        public Builder priority(MaintenancePriority priority) { instance.priority = priority; return this; }
        public MaintenanceRequestDto build() { return instance; }
    }
}
