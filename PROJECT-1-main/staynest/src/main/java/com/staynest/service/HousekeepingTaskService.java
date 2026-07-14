package com.staynest.service;

import com.staynest.dto.request.HousekeepingTaskRequestDto;
import com.staynest.dto.response.HousekeepingTaskResponseDto;
import com.staynest.enums.TaskStatus;
import java.util.List;

public interface HousekeepingTaskService {
    HousekeepingTaskResponseDto createTask(HousekeepingTaskRequestDto dto);
    HousekeepingTaskResponseDto assignTask(Integer taskId, Integer staffId);
    HousekeepingTaskResponseDto updateTaskStatus(Integer taskId, TaskStatus status);
    List<HousekeepingTaskResponseDto> getTasksByStatus(TaskStatus status);
    List<HousekeepingTaskResponseDto> getTasksByRoom(Integer roomId);
    List<HousekeepingTaskResponseDto> getAllTasks();
}
