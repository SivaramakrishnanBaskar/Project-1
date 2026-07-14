package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.RatePlanRequestDto;
import com.staynest.dto.response.RatePlanResponseDto;
import com.staynest.entity.RatePlan;
import com.staynest.entity.RoomType;
import com.staynest.enums.RatePlanStatus;
import com.staynest.repository.RatePlanRepository;
import com.staynest.repository.RoomTypeRepository;
import com.staynest.service.RatePlanService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RatePlanServiceImpl implements RatePlanService {
    private static final Logger log = LoggerFactory.getLogger(RatePlanServiceImpl.class);

    private final RatePlanRepository ratePlanRepository;
    private final RoomTypeRepository roomTypeRepository;

    private RatePlanResponseDto toDto(RatePlan r) {
        return RatePlanResponseDto.builder()
                .ratePlanId(r.getRatePlanId()).roomTypeId(r.getRoomType().getRoomTypeId())
                .name(r.getName()).pricePerNight(r.getPricePerNight())
                .validFrom(r.getValidFrom()).validTo(r.getValidTo())
                .mealPlanIncluded(r.getMealPlanIncluded()).status(r.getStatus()).build();
    }


    public RatePlanServiceImpl(RatePlanRepository ratePlanRepository, RoomTypeRepository roomTypeRepository) {
        this.ratePlanRepository = ratePlanRepository;
        this.roomTypeRepository = roomTypeRepository;
    }
    @Override
    public RatePlanResponseDto createRatePlan(RatePlanRequestDto dto) {
        log.info("Creating rate plan: {}", dto.getName());
        RoomType roomType = roomTypeRepository.findById(dto.getRoomTypeId())
                .orElseThrow(() -> new BadRequestException("Invalid roomTypeId: " + dto.getRoomTypeId()));
        RatePlan rp = RatePlan.builder().roomType(roomType).name(dto.getName())
                .pricePerNight(dto.getPricePerNight()).validFrom(dto.getValidFrom())
                .validTo(dto.getValidTo()).mealPlanIncluded(dto.getMealPlanIncluded())
                .status(RatePlanStatus.ACTIVE).build();
        return toDto(ratePlanRepository.save(rp));
    }

    @Override
    public RatePlanResponseDto getRatePlanById(Integer id) {
        return toDto(ratePlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RatePlan not found: " + id)));
    }

    @Override
    public List<RatePlanResponseDto> getActivePlansForRoomType(Integer roomTypeId, LocalDate date) {
        return ratePlanRepository.findActiveByRoomTypeId(roomTypeId, date).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public RatePlanResponseDto updateStatus(Integer id, RatePlanStatus status) {
        RatePlan rp = ratePlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RatePlan not found: " + id));
        rp.setStatus(status);
        return toDto(ratePlanRepository.save(rp));
    }

    @Override
    public List<RatePlanResponseDto> getAllRatePlans() {
        return ratePlanRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
}
