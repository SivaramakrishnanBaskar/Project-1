package com.staynest.dto.response;

import com.staynest.enums.DiningResStatus;
import java.time.LocalDate;
import java.time.LocalTime;

public class DiningReservationResponseDto {
    private Integer diningResId;
    private Integer guestId;
    private Integer stayId;
    private String restaurantOutlet;
    private LocalDate date;
    private LocalTime time;
    private Integer covers;
    private DiningResStatus status;

    public DiningReservationResponseDto() {}

    public Integer getDiningResId() { return this.diningResId; }
    public void setDiningResId(Integer diningResId) { this.diningResId = diningResId; }
    public Integer getGuestId() { return this.guestId; }
    public void setGuestId(Integer guestId) { this.guestId = guestId; }
    public Integer getStayId() { return this.stayId; }
    public void setStayId(Integer stayId) { this.stayId = stayId; }
    public String getRestaurantOutlet() { return this.restaurantOutlet; }
    public void setRestaurantOutlet(String restaurantOutlet) { this.restaurantOutlet = restaurantOutlet; }
    public LocalDate getDate() { return this.date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getTime() { return this.time; }
    public void setTime(LocalTime time) { this.time = time; }
    public Integer getCovers() { return this.covers; }
    public void setCovers(Integer covers) { this.covers = covers; }
    public DiningResStatus getStatus() { return this.status; }
    public void setStatus(DiningResStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final DiningReservationResponseDto instance = new DiningReservationResponseDto();
        public Builder diningResId(Integer diningResId) { instance.diningResId = diningResId; return this; }
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder restaurantOutlet(String restaurantOutlet) { instance.restaurantOutlet = restaurantOutlet; return this; }
        public Builder date(LocalDate date) { instance.date = date; return this; }
        public Builder time(LocalTime time) { instance.time = time; return this; }
        public Builder covers(Integer covers) { instance.covers = covers; return this; }
        public Builder status(DiningResStatus status) { instance.status = status; return this; }
        public DiningReservationResponseDto build() { return instance; }
    }
}
