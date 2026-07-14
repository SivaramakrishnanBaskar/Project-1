package com.staynest.repository;

import com.staynest.entity.MaintenanceRequest;
import com.staynest.enums.MaintenancePriority;
import com.staynest.enums.MaintenanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Integer> {
    List<MaintenanceRequest> findByRoomId(Integer roomId);
    List<MaintenanceRequest> findByStatus(MaintenanceStatus status);
    List<MaintenanceRequest> findByPriority(MaintenancePriority priority);
}
