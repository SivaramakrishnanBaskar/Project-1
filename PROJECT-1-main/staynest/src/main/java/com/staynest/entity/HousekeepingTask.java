package com.staynest.entity;

import com.staynest.enums.TaskStatus;
import com.staynest.enums.TaskType;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "HousekeepingTask")
public class HousekeepingTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TaskID")
    private Integer taskId;

    @Column(name = "RoomID")
    private Integer roomId;

    @Enumerated(EnumType.STRING)
    @Column(name = "TaskType")
    private TaskType taskType;

    @Column(name = "AssignedToID")
    private Integer assignedToId;

    @Column(name = "AssignedDate")
    private LocalDate assignedDate;

    @Column(name = "CompletedAt")
    private LocalDateTime completedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private TaskStatus status;

    public HousekeepingTask() {}

    public Integer getTaskId() { return this.taskId; }
    public void setTaskId(Integer taskId) { this.taskId = taskId; }
    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public TaskType getTaskType() { return this.taskType; }
    public void setTaskType(TaskType taskType) { this.taskType = taskType; }
    public Integer getAssignedToId() { return this.assignedToId; }
    public void setAssignedToId(Integer assignedToId) { this.assignedToId = assignedToId; }
    public LocalDate getAssignedDate() { return this.assignedDate; }
    public void setAssignedDate(LocalDate assignedDate) { this.assignedDate = assignedDate; }
    public LocalDateTime getCompletedAt() { return this.completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public TaskStatus getStatus() { return this.status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final HousekeepingTask instance = new HousekeepingTask();
        public Builder taskId(Integer taskId) { instance.taskId = taskId; return this; }
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder taskType(TaskType taskType) { instance.taskType = taskType; return this; }
        public Builder assignedToId(Integer assignedToId) { instance.assignedToId = assignedToId; return this; }
        public Builder assignedDate(LocalDate assignedDate) { instance.assignedDate = assignedDate; return this; }
        public Builder completedAt(LocalDateTime completedAt) { instance.completedAt = completedAt; return this; }
        public Builder status(TaskStatus status) { instance.status = status; return this; }
        public HousekeepingTask build() { return instance; }
    }
}
