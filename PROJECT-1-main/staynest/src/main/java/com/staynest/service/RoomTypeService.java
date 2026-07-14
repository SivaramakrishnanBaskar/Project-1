package com.staynest.service;

import com.staynest.dto.request.RoomTypeRequestDto;
import com.staynest.dto.response.RoomTypeResponseDto;
import com.staynest.enums.RoomTypeStatus;
import java.util.List;

public interface RoomTypeService {
    RoomTypeResponseDto createRoomType(RoomTypeRequestDto dto);
    List<RoomTypeResponseDto> getAllRoomTypes();
    RoomTypeResponseDto getRoomTypeById(Integer id);
    RoomTypeResponseDto updateStatus(Integer id, RoomTypeStatus status);
}
