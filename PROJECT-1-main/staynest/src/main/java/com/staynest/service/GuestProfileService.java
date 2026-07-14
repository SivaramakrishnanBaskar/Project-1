package com.staynest.service;

import com.staynest.dto.request.GuestProfileRequestDto;
import com.staynest.dto.response.GuestProfileResponseDto;
import com.staynest.enums.LoyaltyTier;
import java.util.List;

public interface GuestProfileService {
    GuestProfileResponseDto createGuestProfile(GuestProfileRequestDto dto);
    GuestProfileResponseDto getGuestById(Integer id);
    GuestProfileResponseDto getGuestByEmail(String email);
    List<GuestProfileResponseDto> getAllGuests();
    List<GuestProfileResponseDto> getByLoyaltyTier(LoyaltyTier tier);
    GuestProfileResponseDto updateLoyaltyTier(Integer id, LoyaltyTier tier);
    GuestProfileResponseDto blacklistGuest(Integer id);
}
