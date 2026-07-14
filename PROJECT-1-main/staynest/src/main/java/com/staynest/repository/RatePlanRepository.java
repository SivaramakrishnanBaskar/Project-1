package com.staynest.repository;

import com.staynest.entity.RatePlan;
import com.staynest.enums.RatePlanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface RatePlanRepository extends JpaRepository<RatePlan, Integer> {
    List<RatePlan> findByRoomType_RoomTypeId(Integer roomTypeId);
    List<RatePlan> findByStatus(RatePlanStatus status);

    @Query("SELECT r FROM RatePlan r WHERE r.roomType.roomTypeId = :roomTypeId AND r.status = 'ACTIVE' AND r.validFrom <= :date AND r.validTo >= :date")
    List<RatePlan> findActiveByRoomTypeId(@Param("roomTypeId") Integer roomTypeId, @Param("date") LocalDate date);
}
