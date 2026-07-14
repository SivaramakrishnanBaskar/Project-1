package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.HousekeepingTaskRequestDto;
import com.staynest.dto.response.HousekeepingTaskResponseDto;
import com.staynest.entity.HousekeepingTask;
import com.staynest.enums.TaskStatus;
import com.staynest.repository.HousekeepingTaskRepository;
import com.staynest.service.HousekeepingTaskService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HousekeepingTaskServiceImpl implements HousekeepingTaskService {
    private static final Logger log = LoggerFactory.getLogger(HousekeepingTaskServiceImpl.class);

    private final HousekeepingTaskRepository taskRepository;

    private HousekeepingTaskResponseDto toDto(HousekeepingTask t) {
        return HousekeepingTaskResponseDto.builder()
                .taskId(t.getTaskId()).roomId(t.getRoomId()).taskType(t.getTaskType())
                .assignedToId(t.getAssignedToId()).assignedDate(t.getAssignedDate())
                .completedAt(t.getCompletedAt()).status(t.getStatus()).build();
    }


    public HousekeepingTaskServiceImpl(HousekeepingTaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    @Override
    public HousekeepingTaskResponseDto createTask(HousekeepingTaskRequestDto dto) {
        log.info("Creating housekeeping task for roomId={}", dto.getRoomId());
        HousekeepingTask task = HousekeepingTask.builder()
                .roomId(dto.getRoomId()).taskType(dto.getTaskType())
                .assignedToId(dto.getAssignedToId()).assignedDate(dto.getAssignedDate())
                .status(TaskStatus.PENDING).build();
        return toDto(taskRepository.save(task));
    }

    @Override
    public HousekeepingTaskResponseDto assignTask(Integer taskId, Integer staffId) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        task.setAssignedToId(staffId);
        return toDto(taskRepository.save(task));
    }

    @Override
    public HousekeepingTaskResponseDto updateTaskStatus(Integer taskId, TaskStatus status) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        task.setStatus(status);
        if (status == TaskStatus.DONE) task.setCompletedAt(LocalDateTime.now());
        return toDto(taskRepository.save(task));
    }

    @Override
    public List<HousekeepingTaskResponseDto> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<HousekeepingTaskResponseDto> getTasksByRoom(Integer roomId) {
        return taskRepository.findByRoomId(roomId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<HousekeepingTaskResponseDto> getAllTasks() {
        return taskRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
}
