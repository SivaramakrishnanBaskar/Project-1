package com.staynest.entity;

import com.staynest.enums.MaintenancePriority;
import com.staynest.enums.MaintenanceStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "MaintenanceRequest")
public class MaintenanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RequestID")
    private Integer requestId;

    @Column(name = "RoomID")
    private Integer roomId;

    @Column(name = "ReportedBy")
    private Integer reportedBy;

    @Column(name = "IssueDescription", columnDefinition = "TEXT")
    private String issueDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "Priority")
    private MaintenancePriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private MaintenanceStatus status;

    @Column(name = "RaisedDate")
    private LocalDate raisedDate;

    @Column(name = "ResolvedDate")
    private LocalDate resolvedDate;

    public MaintenanceRequest() {}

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
        private final MaintenanceRequest instance = new MaintenanceRequest();
        public Builder requestId(Integer requestId) { instance.requestId = requestId; return this; }
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder reportedBy(Integer reportedBy) { instance.reportedBy = reportedBy; return this; }
        public Builder issueDescription(String issueDescription) { instance.issueDescription = issueDescription; return this; }
        public Builder priority(MaintenancePriority priority) { instance.priority = priority; return this; }
        public Builder status(MaintenanceStatus status) { instance.status = status; return this; }
        public Builder raisedDate(LocalDate raisedDate) { instance.raisedDate = raisedDate; return this; }
        public Builder resolvedDate(LocalDate resolvedDate) { instance.resolvedDate = resolvedDate; return this; }
        public MaintenanceRequest build() { return instance; }
    }
}
