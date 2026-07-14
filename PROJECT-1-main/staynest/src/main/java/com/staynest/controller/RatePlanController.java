package com.staynest.controller;

import com.staynest.dto.request.RatePlanRequestDto;
import com.staynest.dto.response.RatePlanResponseDto;
import com.staynest.enums.RatePlanStatus;
import com.staynest.service.RatePlanService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rate-plans")
public class RatePlanController {

    private final RatePlanService ratePlanService;

    @PostMapping
    public ResponseEntity<RatePlanResponseDto> create(@RequestBody RatePlanRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ratePlanService.createRatePlan(dto));
    }

    @GetMapping
    public ResponseEntity<List<RatePlanResponseDto>> get(
            @RequestParam(required = false) Integer roomTypeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (roomTypeId != null && date != null)
            return ResponseEntity.ok(ratePlanService.getActivePlansForRoomType(roomTypeId, date));
        return ResponseEntity.ok(ratePlanService.getAllRatePlans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RatePlanResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ratePlanService.getRatePlanById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RatePlanResponseDto> updateStatus(@PathVariable Integer id,
                                                             @RequestParam RatePlanStatus status) {
        return ResponseEntity.ok(ratePlanService.updateStatus(id, status));
    }

    public RatePlanController(RatePlanService ratePlanService) {
        this.ratePlanService = ratePlanService;
    }
}
