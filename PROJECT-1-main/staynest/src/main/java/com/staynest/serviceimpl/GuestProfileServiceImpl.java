package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.GuestProfileRequestDto;
import com.staynest.dto.response.GuestProfileResponseDto;
import com.staynest.entity.GuestProfile;
import com.staynest.enums.GuestStatus;
import com.staynest.enums.LoyaltyTier;
import com.staynest.repository.GuestProfileRepository;
import com.staynest.service.GuestProfileService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuestProfileServiceImpl implements GuestProfileService {
    private static final Logger log = LoggerFactory.getLogger(GuestProfileServiceImpl.class);

    private final GuestProfileRepository guestProfileRepository;

    private GuestProfileResponseDto toDto(GuestProfile g) {
        return GuestProfileResponseDto.builder()
                .guestId(g.getGuestId()).name(g.getName()).email(g.getEmail())
                .phone(g.getPhone()).nationality(g.getNationality())
                .loyaltyTier(g.getLoyaltyTier()).status(g.getStatus()).build();
    }


    public GuestProfileServiceImpl(GuestProfileRepository guestProfileRepository) {
        this.guestProfileRepository = guestProfileRepository;
    }
    @Override
    public GuestProfileResponseDto createGuestProfile(GuestProfileRequestDto dto) {
        log.info("Creating guest profile: {}", dto.getEmail());
        if (guestProfileRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists: " + dto.getEmail());
        }
        GuestProfile g = GuestProfile.builder().name(dto.getName()).email(dto.getEmail())
                .phone(dto.getPhone()).nationality(dto.getNationality())
                .idDocumentType(dto.getIdDocumentType()).idNumber(dto.getIdNumber())
                .preferencesJson(dto.getPreferencesJson())
                .loyaltyTier(LoyaltyTier.NONE).status(GuestStatus.ACTIVE).build();
        return toDto(guestProfileRepository.save(g));
    }

    @Override
    public GuestProfileResponseDto getGuestById(Integer id) {
        return toDto(guestProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found: " + id)));
    }

    @Override
    public GuestProfileResponseDto getGuestByEmail(String email) {
        return toDto(guestProfileRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found: " + email)));
    }

    @Override
    public List<GuestProfileResponseDto> getAllGuests() {
        return guestProfileRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<GuestProfileResponseDto> getByLoyaltyTier(LoyaltyTier tier) {
        return guestProfileRepository.findByLoyaltyTier(tier).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public GuestProfileResponseDto updateLoyaltyTier(Integer id, LoyaltyTier tier) {
        GuestProfile g = guestProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found: " + id));
        log.info("Updating loyalty tier for guestId={} to {}", id, tier);
        g.setLoyaltyTier(tier);
        return toDto(guestProfileRepository.save(g));
    }

    @Override
    public GuestProfileResponseDto blacklistGuest(Integer id) {
        GuestProfile g = guestProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guest not found: " + id));
        log.info("Blacklisting guestId={}", id);
        g.setStatus(GuestStatus.BLACKLISTED);
        return toDto(guestProfileRepository.save(g));
    }
}
