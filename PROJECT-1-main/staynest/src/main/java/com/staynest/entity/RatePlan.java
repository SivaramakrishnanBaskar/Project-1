package com.staynest.entity;

import com.staynest.enums.RatePlanName;
import com.staynest.enums.RatePlanStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "RatePlan")
public class RatePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RatePlanID")
    private Integer ratePlanId;

    @ManyToOne
    @JoinColumn(name = "RoomTypeID")
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    @Column(name = "Name", nullable = false)
    private RatePlanName name;

    @Column(name = "PricePerNight")
    private Double pricePerNight;

    @Column(name = "ValidFrom")
    private LocalDate validFrom;

    @Column(name = "ValidTo")
    private LocalDate validTo;

    @Column(name = "MealPlanIncluded")
    private Boolean mealPlanIncluded;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private RatePlanStatus status;

    public RatePlan() {}

    public Integer getRatePlanId() { return this.ratePlanId; }
    public void setRatePlanId(Integer ratePlanId) { this.ratePlanId = ratePlanId; }
    public RoomType getRoomType() { return this.roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }
    public RatePlanName getName() { return this.name; }
    public void setName(RatePlanName name) { this.name = name; }
    public Double getPricePerNight() { return this.pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }
    public LocalDate getValidFrom() { return this.validFrom; }
    public void setValidFrom(LocalDate validFrom) { this.validFrom = validFrom; }
    public LocalDate getValidTo() { return this.validTo; }
    public void setValidTo(LocalDate validTo) { this.validTo = validTo; }
    public Boolean getMealPlanIncluded() { return this.mealPlanIncluded; }
    public void setMealPlanIncluded(Boolean mealPlanIncluded) { this.mealPlanIncluded = mealPlanIncluded; }
    public RatePlanStatus getStatus() { return this.status; }
    public void setStatus(RatePlanStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final RatePlan instance = new RatePlan();
        public Builder ratePlanId(Integer ratePlanId) { instance.ratePlanId = ratePlanId; return this; }
        public Builder roomType(RoomType roomType) { instance.roomType = roomType; return this; }
        public Builder name(RatePlanName name) { instance.name = name; return this; }
        public Builder pricePerNight(Double pricePerNight) { instance.pricePerNight = pricePerNight; return this; }
        public Builder validFrom(LocalDate validFrom) { instance.validFrom = validFrom; return this; }
        public Builder validTo(LocalDate validTo) { instance.validTo = validTo; return this; }
        public Builder mealPlanIncluded(Boolean mealPlanIncluded) { instance.mealPlanIncluded = mealPlanIncluded; return this; }
        public Builder status(RatePlanStatus status) { instance.status = status; return this; }
        public RatePlan build() { return instance; }
    }
}
