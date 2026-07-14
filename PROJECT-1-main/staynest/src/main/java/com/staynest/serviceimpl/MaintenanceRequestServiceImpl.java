package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.MaintenanceRequestDto;
import com.staynest.dto.response.MaintenanceRequestResponseDto;
import com.staynest.entity.MaintenanceRequest;
import com.staynest.enums.MaintenanceStatus;
import com.staynest.repository.MaintenanceRequestRepository;
import com.staynest.service.MaintenanceRequestService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaintenanceRequestServiceImpl implements MaintenanceRequestService {
    private static final Logger log = LoggerFactory.getLogger(MaintenanceRequestServiceImpl.class);

    private final MaintenanceRequestRepository maintenanceRepo;

    private MaintenanceRequestResponseDto toDto(MaintenanceRequest m) {
        return MaintenanceRequestResponseDto.builder()
                .requestId(m.getRequestId()).roomId(m.getRoomId()).reportedBy(m.getReportedBy())
                .issueDescription(m.getIssueDescription()).priority(m.getPriority())
                .status(m.getStatus()).raisedDate(m.getRaisedDate()).resolvedDate(m.getResolvedDate()).build();
    }


    public MaintenanceRequestServiceImpl(MaintenanceRequestRepository maintenanceRepo) {
        this.maintenanceRepo = maintenanceRepo;
    }
    @Override
    public MaintenanceRequestResponseDto reportIssue(MaintenanceRequestDto dto) {
        log.info("Reporting maintenance issue for roomId={}", dto.getRoomId());
        MaintenanceRequest m = MaintenanceRequest.builder()
                .roomId(dto.getRoomId()).reportedBy(dto.getReportedBy())
                .issueDescription(dto.getIssueDescription()).priority(dto.getPriority())
                .status(MaintenanceStatus.OPEN).raisedDate(LocalDate.now()).build();
        return toDto(maintenanceRepo.save(m));
    }

    @Override
    public MaintenanceRequestResponseDto updateStatus(Integer id, MaintenanceStatus status) {
        MaintenanceRequest m = maintenanceRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance request not found: " + id));
        m.setStatus(status);
        return toDto(maintenanceRepo.save(m));
    }

    @Override
    public MaintenanceRequestResponseDto resolveRequest(Integer id) {
        MaintenanceRequest m = maintenanceRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance request not found: " + id));
        log.info("Resolving maintenance requestId={}", id);
        m.setStatus(MaintenanceStatus.RESOLVED);
        m.setResolvedDate(LocalDate.now());
        return toDto(maintenanceRepo.save(m));
    }

    @Override
    public List<MaintenanceRequestResponseDto> getByRoom(Integer roomId) {
        return maintenanceRepo.findByRoomId(roomId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<MaintenanceRequestResponseDto> getByStatus(MaintenanceStatus status) {
        return maintenanceRepo.findByStatus(status).stream().map(this::toDto).collect(Collectors.toList());
    }
}
