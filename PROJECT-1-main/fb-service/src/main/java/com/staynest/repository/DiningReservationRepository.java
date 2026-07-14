package com.staynest.repository;

import com.staynest.entity.DiningReservation;
import com.staynest.enums.DiningResStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface DiningReservationRepository extends JpaRepository<DiningReservation, Integer> {
    List<DiningReservation> findByGuestId(Integer guestId);
    List<DiningReservation> findByDate(LocalDate date);
    List<DiningReservation> findByStatus(DiningResStatus status);
}
