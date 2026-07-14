package com.staynest.service;

import com.staynest.dto.request.DiningReservationRequestDto;
import com.staynest.dto.response.DiningReservationResponseDto;
import com.staynest.enums.DiningResStatus;
import java.time.LocalDate;
import java.util.List;

public interface DiningReservationService {
    DiningReservationResponseDto createReservation(DiningReservationRequestDto dto);
    List<DiningReservationResponseDto> getByGuest(Integer guestId);
    List<DiningReservationResponseDto> getReservationsByDate(LocalDate date);
    DiningReservationResponseDto updateReservationStatus(Integer id, DiningResStatus status);
}
