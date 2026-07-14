package com.staynest.service;

import com.staynest.dto.request.FolioItemRequestDto;
import com.staynest.dto.response.FolioItemResponseDto;
import com.staynest.dto.response.StayRecordResponseDto;
import java.util.List;

public interface StayRecordService {
    StayRecordResponseDto checkIn(Integer reservationId, Integer roomId);
    FolioItemResponseDto postFolioItem(Integer stayId, FolioItemRequestDto dto);
    StayRecordResponseDto checkOut(Integer stayId);
    StayRecordResponseDto getStayById(Integer id);
    List<StayRecordResponseDto> getStaysByGuest(Integer guestId);
    List<FolioItemResponseDto> getFolioItems(Integer stayId);
}
