package com.staynest.controller;

import com.staynest.dto.request.RoomRequestDto;
import com.staynest.dto.response.RoomResponseDto;
import com.staynest.enums.RoomStatus;
import com.staynest.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomResponseDto> addRoom(@RequestBody RoomRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.addRoom(dto));
    }

    @GetMapping
    public ResponseEntity<List<RoomResponseDto>> getRooms(@RequestParam(required = false) RoomStatus status,
                                                           @RequestParam(required = false) Integer roomTypeId) {
        if (status != null) return ResponseEntity.ok(roomService.getRoomsByStatus(status));
        if (roomTypeId != null) return ResponseEntity.ok(roomService.getRoomsByType(roomTypeId));
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    @GetMapping("/available")
    public ResponseEntity<List<RoomResponseDto>> getAvailable() {
        return ResponseEntity.ok(roomService.getAvailableRooms());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RoomResponseDto> updateStatus(@PathVariable Integer id,
                                                         @RequestParam RoomStatus status) {
        return ResponseEntity.ok(roomService.updateRoomStatus(id, status));
    }

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
}
