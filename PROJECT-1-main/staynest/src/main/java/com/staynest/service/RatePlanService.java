package com.staynest.service;

import com.staynest.dto.request.RatePlanRequestDto;
import com.staynest.dto.response.RatePlanResponseDto;
import com.staynest.enums.RatePlanStatus;
import java.time.LocalDate;
import java.util.List;

public interface RatePlanService {
    RatePlanResponseDto createRatePlan(RatePlanRequestDto dto);
    RatePlanResponseDto getRatePlanById(Integer id);
    List<RatePlanResponseDto> getActivePlansForRoomType(Integer roomTypeId, LocalDate date);
    RatePlanResponseDto updateStatus(Integer id, RatePlanStatus status);
    List<RatePlanResponseDto> getAllRatePlans();
}
