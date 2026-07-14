package com.staynest.controller;

import com.staynest.dto.response.AuditLogResponseDto;
import com.staynest.service.AuditLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController {

    private final AuditLogService auditLogService;

    @GetMapping
    public ResponseEntity<List<AuditLogResponseDto>> getAll() {
        return ResponseEntity.ok(auditLogService.getAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogResponseDto>> getByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(auditLogService.getByUserId(userId));
    }

    public AuditLogController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }
}
