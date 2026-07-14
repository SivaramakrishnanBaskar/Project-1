package com.staynest.repository;

import com.staynest.entity.Reservation;
import com.staynest.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByGuest_GuestId(Integer guestId);
    List<Reservation> findByStatus(ReservationStatus status);
    List<Reservation> findByCheckInDate(LocalDate checkInDate);
    List<Reservation> findByCheckInDateBetween(LocalDate start, LocalDate end);
}
