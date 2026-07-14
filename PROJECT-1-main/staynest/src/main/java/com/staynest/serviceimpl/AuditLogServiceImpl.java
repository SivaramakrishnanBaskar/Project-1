package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.dto.response.AuditLogResponseDto;
import com.staynest.entity.AuditLog;
import com.staynest.repository.AuditLogRepository;
import com.staynest.service.AuditLogService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditLogServiceImpl implements AuditLogService {
    private static final Logger log = LoggerFactory.getLogger(AuditLogServiceImpl.class);

    private final AuditLogRepository auditLogRepository;

    private AuditLogResponseDto toDto(AuditLog a) {
        return AuditLogResponseDto.builder()
                .auditId(a.getAuditId())
                .userId(a.getUserId())
                .action(a.getAction())
                .entityType(a.getEntityType())
                .timestamp(a.getTimestamp())
                .build();
    }


    public AuditLogServiceImpl(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }
    @Override
    public void logAction(Integer userId, String action, String entityType, Integer entityId) {
        log.info("Audit: userId={} action={} entityType={} entityId={}", userId, action, entityType, entityId);
        auditLogRepository.save(AuditLog.builder()
                .userId(userId).action(action).entityType(entityType).build());
    }

    @Override
    public List<AuditLogResponseDto> getByUserId(Integer userId) {
        return auditLogRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponseDto> getByAction(String action) {
        return auditLogRepository.findByAction(action).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponseDto> getAll() {
        return auditLogRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
}
