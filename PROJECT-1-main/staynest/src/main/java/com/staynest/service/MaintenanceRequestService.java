package com.staynest.service;

import com.staynest.dto.request.MaintenanceRequestDto;
import com.staynest.dto.response.MaintenanceRequestResponseDto;
import com.staynest.enums.MaintenanceStatus;
import java.util.List;

public interface MaintenanceRequestService {
    MaintenanceRequestResponseDto reportIssue(MaintenanceRequestDto dto);
    MaintenanceRequestResponseDto updateStatus(Integer id, MaintenanceStatus status);
    MaintenanceRequestResponseDto resolveRequest(Integer id);
    List<MaintenanceRequestResponseDto> getByRoom(Integer roomId);
    List<MaintenanceRequestResponseDto> getByStatus(MaintenanceStatus status);
}
