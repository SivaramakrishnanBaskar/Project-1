package com.staynest.dto.request;


public class RoomRequestDto {
    private String roomNumber;
    private Integer floor;
    private Integer roomTypeId;
    private Integer propertyId;

    public RoomRequestDto() {}

    public String getRoomNumber() { return this.roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getFloor() { return this.floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
    public Integer getPropertyId() { return this.propertyId; }
    public void setPropertyId(Integer propertyId) { this.propertyId = propertyId; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final RoomRequestDto instance = new RoomRequestDto();
        public Builder roomNumber(String roomNumber) { instance.roomNumber = roomNumber; return this; }
        public Builder floor(Integer floor) { instance.floor = floor; return this; }
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public RoomRequestDto build() { return instance; }
    }
}
