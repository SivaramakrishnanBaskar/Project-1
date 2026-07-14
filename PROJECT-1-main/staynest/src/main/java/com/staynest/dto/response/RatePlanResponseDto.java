package com.staynest.dto.response;

import com.staynest.enums.RatePlanName;
import com.staynest.enums.RatePlanStatus;
import java.time.LocalDate;

public class RatePlanResponseDto {
    private Integer ratePlanId;
    private Integer roomTypeId;
    private RatePlanName name;
    private Double pricePerNight;
    private LocalDate validFrom;
    private LocalDate validTo;
    private Boolean mealPlanIncluded;
    private RatePlanStatus status;

    public RatePlanResponseDto() {}

    public Integer getRatePlanId() { return this.ratePlanId; }
    public void setRatePlanId(Integer ratePlanId) { this.ratePlanId = ratePlanId; }
    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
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
        private final RatePlanResponseDto instance = new RatePlanResponseDto();
        public Builder ratePlanId(Integer ratePlanId) { instance.ratePlanId = ratePlanId; return this; }
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder name(RatePlanName name) { instance.name = name; return this; }
        public Builder pricePerNight(Double pricePerNight) { instance.pricePerNight = pricePerNight; return this; }
        public Builder validFrom(LocalDate validFrom) { instance.validFrom = validFrom; return this; }
        public Builder validTo(LocalDate validTo) { instance.validTo = validTo; return this; }
        public Builder mealPlanIncluded(Boolean mealPlanIncluded) { instance.mealPlanIncluded = mealPlanIncluded; return this; }
        public Builder status(RatePlanStatus status) { instance.status = status; return this; }
        public RatePlanResponseDto build() { return instance; }
    }
}
