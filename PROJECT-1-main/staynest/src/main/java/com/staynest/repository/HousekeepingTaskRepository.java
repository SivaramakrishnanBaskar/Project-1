package com.staynest.repository;

import com.staynest.entity.HousekeepingTask;
import com.staynest.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HousekeepingTaskRepository extends JpaRepository<HousekeepingTask, Integer> {
    List<HousekeepingTask> findByRoomId(Integer roomId);
    List<HousekeepingTask> findByStatus(TaskStatus status);
    List<HousekeepingTask> findByAssignedToId(Integer assignedToId);
}
