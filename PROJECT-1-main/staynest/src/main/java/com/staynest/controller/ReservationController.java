package com.staynest.controller;

import com.staynest.dto.request.ReservationRequestDto;
import com.staynest.dto.response.ReservationResponseDto;
import com.staynest.enums.ReservationStatus;
import com.staynest.service.ReservationService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponseDto> create(@RequestBody ReservationRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.createReservation(dto));
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> get(
            @RequestParam(required = false) Integer guestId,
            @RequestParam(required = false) ReservationStatus status) {
        if (guestId != null) return ResponseEntity.ok(reservationService.getReservationsByGuest(guestId));
        if (status != null) return ResponseEntity.ok(reservationService.getByStatus(status));
        return ResponseEntity.ok(reservationService.getByStatus(null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponseDto> cancel(@PathVariable Integer id) {
        return ResponseEntity.ok(reservationService.cancelReservation(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ReservationResponseDto> updateStatus(@PathVariable Integer id,
                                                                @RequestParam ReservationStatus status) {
        return ResponseEntity.ok(reservationService.updateReservationStatus(id, status));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<ReservationResponseDto>> getUpcoming(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(reservationService.getUpcomingReservations(date));
    }

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
}
