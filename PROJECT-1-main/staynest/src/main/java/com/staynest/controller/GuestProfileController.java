package com.staynest.controller;

import com.staynest.dto.request.GuestProfileRequestDto;
import com.staynest.dto.response.GuestProfileResponseDto;
import com.staynest.enums.LoyaltyTier;
import com.staynest.service.GuestProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestProfileController {

    private final GuestProfileService guestProfileService;

    @PostMapping
    public ResponseEntity<GuestProfileResponseDto> create(@RequestBody GuestProfileRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestProfileService.createGuestProfile(dto));
    }

    @GetMapping
    public ResponseEntity<List<GuestProfileResponseDto>> getAll(
            @RequestParam(required = false) LoyaltyTier loyaltyTier) {
        if (loyaltyTier != null) return ResponseEntity.ok(guestProfileService.getByLoyaltyTier(loyaltyTier));
        return ResponseEntity.ok(guestProfileService.getAllGuests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuestProfileResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(guestProfileService.getGuestById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<GuestProfileResponseDto> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(guestProfileService.getGuestByEmail(email));
    }

    @PatchMapping("/{id}/loyalty")
    public ResponseEntity<GuestProfileResponseDto> updateLoyalty(@PathVariable Integer id,
                                                                   @RequestParam LoyaltyTier tier) {
        return ResponseEntity.ok(guestProfileService.updateLoyaltyTier(id, tier));
    }

    @PatchMapping("/{id}/blacklist")
    public ResponseEntity<GuestProfileResponseDto> blacklist(@PathVariable Integer id) {
        return ResponseEntity.ok(guestProfileService.blacklistGuest(id));
    }

    public GuestProfileController(GuestProfileService guestProfileService) {
        this.guestProfileService = guestProfileService;
    }
}
