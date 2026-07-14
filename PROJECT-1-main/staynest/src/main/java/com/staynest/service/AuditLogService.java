package com.staynest.service;

import com.staynest.dto.response.AuditLogResponseDto;
import java.util.List;

public interface AuditLogService {
    void logAction(Integer userId, String action, String entityType, Integer entityId);
    List<AuditLogResponseDto> getByUserId(Integer userId);
    List<AuditLogResponseDto> getByAction(String action);
    List<AuditLogResponseDto> getAll();
}
