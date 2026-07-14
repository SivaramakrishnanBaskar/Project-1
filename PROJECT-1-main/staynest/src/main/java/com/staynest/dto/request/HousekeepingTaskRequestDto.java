package com.staynest.dto.request;

import com.staynest.enums.TaskType;
import java.time.LocalDate;

public class HousekeepingTaskRequestDto {
    private Integer roomId;
    private TaskType taskType;
    private Integer assignedToId;
    private LocalDate assignedDate;

    public HousekeepingTaskRequestDto() {}

    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public TaskType getTaskType() { return this.taskType; }
    public void setTaskType(TaskType taskType) { this.taskType = taskType; }
    public Integer getAssignedToId() { return this.assignedToId; }
    public void setAssignedToId(Integer assignedToId) { this.assignedToId = assignedToId; }
    public LocalDate getAssignedDate() { return this.assignedDate; }
    public void setAssignedDate(LocalDate assignedDate) { this.assignedDate = assignedDate; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final HousekeepingTaskRequestDto instance = new HousekeepingTaskRequestDto();
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder taskType(TaskType taskType) { instance.taskType = taskType; return this; }
        public Builder assignedToId(Integer assignedToId) { instance.assignedToId = assignedToId; return this; }
        public Builder assignedDate(LocalDate assignedDate) { instance.assignedDate = assignedDate; return this; }
        public HousekeepingTaskRequestDto build() { return instance; }
    }
}
