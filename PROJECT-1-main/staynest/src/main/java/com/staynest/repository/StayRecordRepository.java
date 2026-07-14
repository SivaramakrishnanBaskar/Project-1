package com.staynest.repository;

import com.staynest.entity.StayRecord;
import com.staynest.enums.StayStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StayRecordRepository extends JpaRepository<StayRecord, Integer> {
    List<StayRecord> findByGuestId(Integer guestId);
    List<StayRecord> findByStatus(StayStatus status);
    Optional<StayRecord> findByReservationId(Integer reservationId);
}
