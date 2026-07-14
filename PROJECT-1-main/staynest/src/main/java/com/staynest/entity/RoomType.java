package com.staynest.entity;

import com.staynest.enums.RoomTypeName;
import com.staynest.enums.RoomTypeStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "RoomType")
public class RoomType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RoomTypeID")
    private Integer roomTypeId;

    @Enumerated(EnumType.STRING)
    @Column(name = "Name", nullable = false)
    private RoomTypeName name;

    @Column(name = "BedConfiguration", length = 100)
    private String bedConfiguration;

    @Column(name = "MaxOccupancy")
    private Integer maxOccupancy;

    @Column(name = "BaseRate")
    private Double baseRate;

    @Column(name = "AmenitiesList", columnDefinition = "TEXT")
    private String amenitiesList;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private RoomTypeStatus status;

    public RoomType() {}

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
        private final RoomType instance = new RoomType();
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder name(RoomTypeName name) { instance.name = name; return this; }
        public Builder bedConfiguration(String bedConfiguration) { instance.bedConfiguration = bedConfiguration; return this; }
        public Builder maxOccupancy(Integer maxOccupancy) { instance.maxOccupancy = maxOccupancy; return this; }
        public Builder baseRate(Double baseRate) { instance.baseRate = baseRate; return this; }
        public Builder amenitiesList(String amenitiesList) { instance.amenitiesList = amenitiesList; return this; }
        public Builder status(RoomTypeStatus status) { instance.status = status; return this; }
        public RoomType build() { return instance; }
    }
}
