package com.staynest.dto.response;

import com.staynest.enums.GuestStatus;
import com.staynest.enums.LoyaltyTier;

public class GuestProfileResponseDto {
    private Integer guestId;
    private String name;
    private String email;
    private String phone;
    private String nationality;
    private LoyaltyTier loyaltyTier;
    private GuestStatus status;

    public GuestProfileResponseDto() {}

    public Integer getGuestId() { return this.guestId; }
    public void setGuestId(Integer guestId) { this.guestId = guestId; }
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return this.phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getNationality() { return this.nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public LoyaltyTier getLoyaltyTier() { return this.loyaltyTier; }
    public void setLoyaltyTier(LoyaltyTier loyaltyTier) { this.loyaltyTier = loyaltyTier; }
    public GuestStatus getStatus() { return this.status; }
    public void setStatus(GuestStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final GuestProfileResponseDto instance = new GuestProfileResponseDto();
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder nationality(String nationality) { instance.nationality = nationality; return this; }
        public Builder loyaltyTier(LoyaltyTier loyaltyTier) { instance.loyaltyTier = loyaltyTier; return this; }
        public Builder status(GuestStatus status) { instance.status = status; return this; }
        public GuestProfileResponseDto build() { return instance; }
    }
}
