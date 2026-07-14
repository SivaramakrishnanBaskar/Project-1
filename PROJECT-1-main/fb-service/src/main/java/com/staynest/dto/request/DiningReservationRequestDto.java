package com.staynest.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public class DiningReservationRequestDto {
    private Integer guestId;
    private Integer stayId;
    private String restaurantOutlet;
    private LocalDate date;
    private LocalTime time;
    private Integer covers;

    public DiningReservationRequestDto() {}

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

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final DiningReservationRequestDto instance = new DiningReservationRequestDto();
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder restaurantOutlet(String restaurantOutlet) { instance.restaurantOutlet = restaurantOutlet; return this; }
        public Builder date(LocalDate date) { instance.date = date; return this; }
        public Builder time(LocalTime time) { instance.time = time; return this; }
        public Builder covers(Integer covers) { instance.covers = covers; return this; }
        public DiningReservationRequestDto build() { return instance; }
    }
}
