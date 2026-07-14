package com.staynest.dto.request;

import com.staynest.enums.RoomTypeName;

public class RoomTypeRequestDto {
    private RoomTypeName name;
    private String bedConfiguration;
    private Integer maxOccupancy;
    private Double baseRate;
    private String amenitiesList;

    public RoomTypeRequestDto() {}

    public RoomTypeName getName() { return this.name; }
    public void setName(RoomTypeName name) { this.name = name; }
    public String getBedConfiguration() { return this.bedConfiguration; }
    public void setBedConfiguration(String bedConfiguration) { this.bedConfiguration = bedConfiguration; }
    public Integer getMaxOccupancy() { return this.maxOccupancy; }
    public void setMaxOccupancy(Integer maxOccupancy) { this.maxOccupancy = maxOccupancy; }
    public Double getBaseRate() { return this.baseRate; }
    public void setBaseRate(Double baseRate) { this.baseRate = baseRate; }
    public String getAmenitiesList() { return this.amenitiesList; }
    public void setAmenitiesList(String amenitiesList) { this.amenitiesList = amenitiesList; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final RoomTypeRequestDto instance = new RoomTypeRequestDto();
        public Builder name(RoomTypeName name) { instance.name = name; return this; }
        public Builder bedConfiguration(String bedConfiguration) { instance.bedConfiguration = bedConfiguration; return this; }
        public Builder maxOccupancy(Integer maxOccupancy) { instance.maxOccupancy = maxOccupancy; return this; }
        public Builder baseRate(Double baseRate) { instance.baseRate = baseRate; return this; }
        public Builder amenitiesList(String amenitiesList) { instance.amenitiesList = amenitiesList; return this; }
        public RoomTypeRequestDto build() { return instance; }
    }
}
