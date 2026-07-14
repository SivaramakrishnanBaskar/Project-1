package com.staynest.controller;

import com.staynest.dto.request.FolioItemRequestDto;
import com.staynest.dto.response.FolioItemResponseDto;
import com.staynest.dto.response.StayRecordResponseDto;
import com.staynest.service.StayRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stay-records")
public class StayRecordController {

    private final StayRecordService stayRecordService;

    @PostMapping("/checkin")
    public ResponseEntity<StayRecordResponseDto> checkIn(@RequestParam Integer reservationId,
                                                          @RequestParam Integer roomId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stayRecordService.checkIn(reservationId, roomId));
    }

    @GetMapping
    public ResponseEntity<List<StayRecordResponseDto>> getByGuest(@RequestParam Integer guestId) {
        return ResponseEntity.ok(stayRecordService.getStaysByGuest(guestId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StayRecordResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(stayRecordService.getStayById(id));
    }

    @PostMapping("/{id}/folio-items")
    public ResponseEntity<FolioItemResponseDto> addCharge(@PathVariable Integer id,
                                                           @RequestBody FolioItemRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stayRecordService.postFolioItem(id, dto));
    }

    @GetMapping("/{id}/folio-items")
    public ResponseEntity<List<FolioItemResponseDto>> getFolioItems(@PathVariable Integer id) {
        return ResponseEntity.ok(stayRecordService.getFolioItems(id));
    }

    @PostMapping("/{id}/checkout")
    public ResponseEntity<StayRecordResponseDto> checkOut(@PathVariable Integer id) {
        return ResponseEntity.ok(stayRecordService.checkOut(id));
    }

    public StayRecordController(StayRecordService stayRecordService) {
        this.stayRecordService = stayRecordService;
    }
}
