package com.staynest.entity;

import com.staynest.enums.RoomStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "Room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RoomID")
    private Integer roomId;

    @Column(name = "RoomNumber", unique = true, length = 10)
    private String roomNumber;

    @Column(name = "Floor")
    private Integer floor;

    @ManyToOne
    @JoinColumn(name = "RoomTypeID")
    private RoomType roomType;

    @Column(name = "PropertyID")
    private Integer propertyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private RoomStatus status;

    public Room() {}

    public Integer getRoomId() { return this.roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }
    public String getRoomNumber() { return this.roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getFloor() { return this.floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public RoomType getRoomType() { return this.roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }
    public Integer getPropertyId() { return this.propertyId; }
    public void setPropertyId(Integer propertyId) { this.propertyId = propertyId; }
    public RoomStatus getStatus() { return this.status; }
    public void setStatus(RoomStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Room instance = new Room();
        public Builder roomId(Integer roomId) { instance.roomId = roomId; return this; }
        public Builder roomNumber(String roomNumber) { instance.roomNumber = roomNumber; return this; }
        public Builder floor(Integer floor) { instance.floor = floor; return this; }
        public Builder roomType(RoomType roomType) { instance.roomType = roomType; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public Builder status(RoomStatus status) { instance.status = status; return this; }
        public Room build() { return instance; }
    }
}
