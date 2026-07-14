package com.staynest.controller;

import com.staynest.dto.request.DiningReservationRequestDto;
import com.staynest.dto.response.DiningReservationResponseDto;
import com.staynest.enums.DiningResStatus;
import com.staynest.service.DiningReservationService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/dining-reservations")
public class DiningReservationController {

    private final DiningReservationService diningService;

    @PostMapping
    public ResponseEntity<DiningReservationResponseDto> create(@RequestBody DiningReservationRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(diningService.createReservation(dto));
    }

    @GetMapping
    public ResponseEntity<List<DiningReservationResponseDto>> get(
            @RequestParam(required = false) Integer guestId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (guestId != null) return ResponseEntity.ok(diningService.getByGuest(guestId));
        if (date != null) return ResponseEntity.ok(diningService.getReservationsByDate(date));
        return ResponseEntity.ok(diningService.getReservationsByDate(LocalDate.now()));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DiningReservationResponseDto> updateStatus(@PathVariable Integer id,
                                                                      @RequestParam DiningResStatus status) {
        return ResponseEntity.ok(diningService.updateReservationStatus(id, status));
    }

    public DiningReservationController(DiningReservationService diningService) {
        this.diningService = diningService;
    }
}
