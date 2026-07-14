package com.staynest.dto.response;

import com.staynest.enums.RoomTypeName;
import com.staynest.enums.RoomTypeStatus;

public class RoomTypeResponseDto {
    private Integer roomTypeId;
    private RoomTypeName name;
    private String bedConfiguration;
    private Integer maxOccupancy;
    private Double baseRate;
    private String amenitiesList;
    private RoomTypeStatus status;

    public RoomTypeResponseDto() {}

    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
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
    public RoomTypeStatus getStatus() { return this.status; }
    public void setStatus(RoomTypeStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final RoomTypeResponseDto instance = new RoomTypeResponseDto();
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder name(RoomTypeName name) { instance.name = name; return this; }
        public Builder bedConfiguration(String bedConfiguration) { instance.bedConfiguration = bedConfiguration; return this; }
        public Builder maxOccupancy(Integer maxOccupancy) { instance.maxOccupancy = maxOccupancy; return this; }
        public Builder baseRate(Double baseRate) { instance.baseRate = baseRate; return this; }
        public Builder amenitiesList(String amenitiesList) { instance.amenitiesList = amenitiesList; return this; }
        public Builder status(RoomTypeStatus status) { instance.status = status; return this; }
        public RoomTypeResponseDto build() { return instance; }
    }
}
