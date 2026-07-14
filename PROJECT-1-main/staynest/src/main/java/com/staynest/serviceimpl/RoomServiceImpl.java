package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.RoomRequestDto;
import com.staynest.dto.response.RoomResponseDto;
import com.staynest.entity.Room;
import com.staynest.entity.RoomType;
import com.staynest.enums.RoomStatus;
import com.staynest.repository.RoomRepository;
import com.staynest.repository.RoomTypeRepository;
import com.staynest.service.RoomService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomServiceImpl implements RoomService {
    private static final Logger log = LoggerFactory.getLogger(RoomServiceImpl.class);

    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;

    private RoomResponseDto toDto(Room r) {
        return RoomResponseDto.builder()
                .roomId(r.getRoomId()).roomNumber(r.getRoomNumber()).floor(r.getFloor())
                .roomTypeId(r.getRoomType().getRoomTypeId())
                .roomTypeName(r.getRoomType().getName().toString())
                .propertyId(r.getPropertyId()).status(r.getStatus()).build();
    }


    public RoomServiceImpl(RoomRepository roomRepository, RoomTypeRepository roomTypeRepository) {
        this.roomRepository = roomRepository;
        this.roomTypeRepository = roomTypeRepository;
    }
    @Override
    public RoomResponseDto addRoom(RoomRequestDto dto) {
        log.info("Adding room: {}", dto.getRoomNumber());
        RoomType roomType = roomTypeRepository.findById(dto.getRoomTypeId())
                .orElseThrow(() -> new BadRequestException("Invalid roomTypeId: " + dto.getRoomTypeId()));
        Room room = Room.builder().roomNumber(dto.getRoomNumber()).floor(dto.getFloor())
                .roomType(roomType).propertyId(dto.getPropertyId()).status(RoomStatus.AVAILABLE).build();
        return toDto(roomRepository.save(room));
    }

    @Override
    public List<RoomResponseDto> getAllRooms() {
        return roomRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public RoomResponseDto getRoomById(Integer id) {
        return toDto(roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + id)));
    }

    @Override
    public List<RoomResponseDto> getRoomsByStatus(RoomStatus status) {
        return roomRepository.findByStatus(status).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RoomResponseDto> getRoomsByType(Integer roomTypeId) {
        return roomRepository.findByRoomType_RoomTypeId(roomTypeId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public RoomResponseDto updateRoomStatus(Integer id, RoomStatus status) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + id));
        log.info("Updating room {} status to {}", id, status);
        room.setStatus(status);
        return toDto(roomRepository.save(room));
    }

    @Override
    public List<RoomResponseDto> getAvailableRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE).stream().map(this::toDto).collect(Collectors.toList());
    }
}
