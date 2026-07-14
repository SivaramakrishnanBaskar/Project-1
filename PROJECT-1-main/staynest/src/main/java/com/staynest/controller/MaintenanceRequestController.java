package com.staynest.controller;

import com.staynest.dto.request.MaintenanceRequestDto;
import com.staynest.dto.response.MaintenanceRequestResponseDto;
import com.staynest.enums.MaintenanceStatus;
import com.staynest.service.MaintenanceRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance-requests")
public class MaintenanceRequestController {

    private final MaintenanceRequestService maintenanceService;

    @PostMapping
    public ResponseEntity<MaintenanceRequestResponseDto> report(@RequestBody MaintenanceRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceService.reportIssue(dto));
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceRequestResponseDto>> get(
            @RequestParam(required = false) Integer roomId,
            @RequestParam(required = false) MaintenanceStatus status) {
        if (roomId != null) return ResponseEntity.ok(maintenanceService.getByRoom(roomId));
        if (status != null) return ResponseEntity.ok(maintenanceService.getByStatus(status));
        return ResponseEntity.ok(maintenanceService.getByStatus(MaintenanceStatus.OPEN));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MaintenanceRequestResponseDto> updateStatus(@PathVariable Integer id,
                                                                       @RequestParam MaintenanceStatus status) {
        return ResponseEntity.ok(maintenanceService.updateStatus(id, status));
    }

    @PatchMapping("/{id}/resolve")
    public ResponseEntity<MaintenanceRequestResponseDto> resolve(@PathVariable Integer id) {
        return ResponseEntity.ok(maintenanceService.resolveRequest(id));
    }

    public MaintenanceRequestController(MaintenanceRequestService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }
}
