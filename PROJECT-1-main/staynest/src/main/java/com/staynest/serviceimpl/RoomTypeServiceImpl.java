package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.RoomTypeRequestDto;
import com.staynest.dto.response.RoomTypeResponseDto;
import com.staynest.entity.RoomType;
import com.staynest.enums.RoomTypeStatus;
import com.staynest.repository.RoomTypeRepository;
import com.staynest.service.RoomTypeService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomTypeServiceImpl implements RoomTypeService {
    private static final Logger log = LoggerFactory.getLogger(RoomTypeServiceImpl.class);

    private final RoomTypeRepository roomTypeRepository;

    private RoomTypeResponseDto toDto(RoomType r) {
        return RoomTypeResponseDto.builder()
                .roomTypeId(r.getRoomTypeId()).name(r.getName())
                .bedConfiguration(r.getBedConfiguration()).maxOccupancy(r.getMaxOccupancy())
                .baseRate(r.getBaseRate()).amenitiesList(r.getAmenitiesList()).status(r.getStatus())
                .build();
    }


    public RoomTypeServiceImpl(RoomTypeRepository roomTypeRepository) {
        this.roomTypeRepository = roomTypeRepository;
    }
    @Override
    public RoomTypeResponseDto createRoomType(RoomTypeRequestDto dto) {
        log.info("Creating room type: {}", dto.getName());
        RoomType r = RoomType.builder().name(dto.getName()).bedConfiguration(dto.getBedConfiguration())
                .maxOccupancy(dto.getMaxOccupancy()).baseRate(dto.getBaseRate())
                .amenitiesList(dto.getAmenitiesList()).status(RoomTypeStatus.ACTIVE).build();
        return toDto(roomTypeRepository.save(r));
    }

    @Override
    public List<RoomTypeResponseDto> getAllRoomTypes() {
        return roomTypeRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public RoomTypeResponseDto getRoomTypeById(Integer id) {
        return toDto(roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RoomType not found: " + id)));
    }

    @Override
    public RoomTypeResponseDto updateStatus(Integer id, RoomTypeStatus status) {
        RoomType r = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RoomType not found: " + id));
        r.setStatus(status);
        return toDto(roomTypeRepository.save(r));
    }
}
