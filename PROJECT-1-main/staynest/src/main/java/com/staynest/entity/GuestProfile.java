package com.staynest.entity;

import com.staynest.enums.GuestStatus;
import com.staynest.enums.LoyaltyTier;
import jakarta.persistence.*;

@Entity
@Table(name = "GuestProfile")
public class GuestProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GuestID")
    private Integer guestId;

    @Column(name = "Name", nullable = false, length = 100)
    private String name;

    @Column(name = "Email", unique = true, nullable = false, length = 150)
    private String email;

    @Column(name = "Phone", length = 20)
    private String phone;

    @Column(name = "Nationality", length = 50)
    private String nationality;

    @Column(name = "IDDocumentType", length = 50)
    private String idDocumentType;

    @Column(name = "IDNumber", length = 100)
    private String idNumber;

    @Column(name = "PreferencesJSON", columnDefinition = "TEXT")
    private String preferencesJson;

    @Enumerated(EnumType.STRING)
    @Column(name = "LoyaltyTier")
    private LoyaltyTier loyaltyTier;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private GuestStatus status;

    public GuestProfile() {}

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
    public String getIdDocumentType() { return this.idDocumentType; }
    public void setIdDocumentType(String idDocumentType) { this.idDocumentType = idDocumentType; }
    public String getIdNumber() { return this.idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    public String getPreferencesJson() { return this.preferencesJson; }
    public void setPreferencesJson(String preferencesJson) { this.preferencesJson = preferencesJson; }
    public LoyaltyTier getLoyaltyTier() { return this.loyaltyTier; }
    public void setLoyaltyTier(LoyaltyTier loyaltyTier) { this.loyaltyTier = loyaltyTier; }
    public GuestStatus getStatus() { return this.status; }
    public void setStatus(GuestStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final GuestProfile instance = new GuestProfile();
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder nationality(String nationality) { instance.nationality = nationality; return this; }
        public Builder idDocumentType(String idDocumentType) { instance.idDocumentType = idDocumentType; return this; }
        public Builder idNumber(String idNumber) { instance.idNumber = idNumber; return this; }
        public Builder preferencesJson(String preferencesJson) { instance.preferencesJson = preferencesJson; return this; }
        public Builder loyaltyTier(LoyaltyTier loyaltyTier) { instance.loyaltyTier = loyaltyTier; return this; }
        public Builder status(GuestStatus status) { instance.status = status; return this; }
        public GuestProfile build() { return instance; }
    }
}
