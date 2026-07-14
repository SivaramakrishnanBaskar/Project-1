package com.staynest.service;

import com.staynest.dto.request.ReservationRequestDto;
import com.staynest.dto.response.ReservationResponseDto;
import com.staynest.enums.ReservationStatus;
import java.time.LocalDate;
import java.util.List;

public interface ReservationService {
    ReservationResponseDto createReservation(ReservationRequestDto dto);
    ReservationResponseDto getReservationById(Integer id);
    List<ReservationResponseDto> getReservationsByGuest(Integer guestId);
    List<ReservationResponseDto> getByStatus(ReservationStatus status);
    ReservationResponseDto cancelReservation(Integer id);
    ReservationResponseDto updateReservationStatus(Integer id, ReservationStatus status);
    List<ReservationResponseDto> getUpcomingReservations(LocalDate date);
}
