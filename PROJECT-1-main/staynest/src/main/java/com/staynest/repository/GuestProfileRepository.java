package com.staynest.repository;

import com.staynest.entity.GuestProfile;
import com.staynest.enums.GuestStatus;
import com.staynest.enums.LoyaltyTier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface GuestProfileRepository extends JpaRepository<GuestProfile, Integer> {
    Optional<GuestProfile> findByEmail(String email);
    List<GuestProfile> findByStatus(GuestStatus status);
    List<GuestProfile> findByLoyaltyTier(LoyaltyTier loyaltyTier);
}
