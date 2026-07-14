package com.staynest.service;

import com.staynest.dto.request.RoomRequestDto;
import com.staynest.dto.response.RoomResponseDto;
import com.staynest.enums.RoomStatus;
import java.util.List;

public interface RoomService {
    RoomResponseDto addRoom(RoomRequestDto dto);
    List<RoomResponseDto> getAllRooms();
    RoomResponseDto getRoomById(Integer id);
    List<RoomResponseDto> getRoomsByStatus(RoomStatus status);
    List<RoomResponseDto> getRoomsByType(Integer roomTypeId);
    RoomResponseDto updateRoomStatus(Integer id, RoomStatus status);
    List<RoomResponseDto> getAvailableRooms();
}
