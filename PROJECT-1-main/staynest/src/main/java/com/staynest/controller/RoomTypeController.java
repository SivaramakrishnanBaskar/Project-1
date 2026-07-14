package com.staynest.controller;

import com.staynest.dto.request.RoomTypeRequestDto;
import com.staynest.dto.response.RoomTypeResponseDto;
import com.staynest.enums.RoomTypeStatus;
import com.staynest.service.RoomTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/room-types")
public class RoomTypeController {

    private final RoomTypeService roomTypeService;

    @PostMapping
    public ResponseEntity<RoomTypeResponseDto> create(@RequestBody RoomTypeRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomTypeService.createRoomType(dto));
    }

    @GetMapping
    public ResponseEntity<List<RoomTypeResponseDto>> getAll() {
        return ResponseEntity.ok(roomTypeService.getAllRoomTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomTypeResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(roomTypeService.getRoomTypeById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RoomTypeResponseDto> updateStatus(@PathVariable Integer id,
                                                             @RequestParam RoomTypeStatus status) {
        return ResponseEntity.ok(roomTypeService.updateStatus(id, status));
    }

    public RoomTypeController(RoomTypeService roomTypeService) {
        this.roomTypeService = roomTypeService;
    }
}
