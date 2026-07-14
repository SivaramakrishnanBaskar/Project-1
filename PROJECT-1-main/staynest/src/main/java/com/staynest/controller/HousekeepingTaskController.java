package com.staynest.controller;

import com.staynest.dto.request.HousekeepingTaskRequestDto;
import com.staynest.dto.response.HousekeepingTaskResponseDto;
import com.staynest.enums.TaskStatus;
import com.staynest.service.HousekeepingTaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/housekeeping-tasks")
public class HousekeepingTaskController {

    private final HousekeepingTaskService taskService;

    @PostMapping
    public ResponseEntity<HousekeepingTaskResponseDto> create(@RequestBody HousekeepingTaskRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(dto));
    }

    @GetMapping
    public ResponseEntity<List<HousekeepingTaskResponseDto>> get(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) Integer roomId) {
        if (status != null) return ResponseEntity.ok(taskService.getTasksByStatus(status));
        if (roomId != null) return ResponseEntity.ok(taskService.getTasksByRoom(roomId));
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<HousekeepingTaskResponseDto> assign(@PathVariable Integer id,
                                                               @RequestParam Integer staffId) {
        return ResponseEntity.ok(taskService.assignTask(id, staffId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<HousekeepingTaskResponseDto> updateStatus(@PathVariable Integer id,
                                                                     @RequestParam TaskStatus status) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, status));
    }

    public HousekeepingTaskController(HousekeepingTaskService taskService) {
        this.taskService = taskService;
    }
}
