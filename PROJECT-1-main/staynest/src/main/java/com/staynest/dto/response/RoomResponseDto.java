package com.staynest.dto.response;

import com.staynest.enums.RoomStatus;

public class RoomResponseDto {
    private Integer roomId;
    private String roomNumber;
    private Integer floor;
    private Integer roomTypeId;
    private String roomTypeName;
    private Integer propertyId;
    private RoomStatus status;

    public RoomResponseDto() {}

    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public String getRoomNumber() { return this.roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getFloor() { return this.floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
    public String getRoomTypeName() { return this.roomTypeName; }
    public void setRoomTypeName(String roomTypeName) { this.roomTypeName = roomTypeName; }
    public Integer getPropertyId() { return this.propertyId; }
    public void setPropertyId(Integer propertyId) { this.propertyId = propertyId; }
    public RoomStatus getStatus() { return this.status; }
    public void setStatus(RoomStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final RoomResponseDto instance = new RoomResponseDto();
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder roomNumber(String roomNumber) { instance.roomNumber = roomNumber; return this; }
        public Builder floor(Integer floor) { instance.floor = floor; return this; }
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder roomTypeName(String roomTypeName) { instance.roomTypeName = roomTypeName; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public Builder status(RoomStatus status) { instance.status = status; return this; }
        public RoomResponseDto build() { return instance; }
    }
}
