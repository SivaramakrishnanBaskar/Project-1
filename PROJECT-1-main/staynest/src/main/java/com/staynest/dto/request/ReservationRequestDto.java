package com.staynest.dto.request;

import com.staynest.enums.BookingChannel;
import java.time.LocalDate;

public class ReservationRequestDto {
    private Integer guestId;
    private Integer roomTypeId;
    private Integer ratePlanId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer adults;
    private Integer children;
    private BookingChannel bookingChannel;

    public ReservationRequestDto() {}

    public Integer getGuestId() { return this.guestId; }
    public void setGuestId(Integer guestId) { this.guestId = guestId; }
    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
    public Integer getRatePlanId() { return this.ratePlanId; }
    public void setRatePlanId(Integer ratePlanId) { this.ratePlanId = ratePlanId; }
    public LocalDate getCheckInDate() { return this.checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
    public LocalDate getCheckOutDate() { return this.checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
    public Integer getAdults() { return this.adults; }
    public void setAdults(Integer adults) { this.adults = adults; }
    public Integer getChildren() { return this.children; }
    public void setChildren(Integer children) { this.children = children; }
    public BookingChannel getBookingChannel() { return this.bookingChannel; }
    public void setBookingChannel(BookingChannel bookingChannel) { this.bookingChannel = bookingChannel; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ReservationRequestDto instance = new ReservationRequestDto();
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder ratePlanId(Integer ratePlanId) { instance.ratePlanId = ratePlanId; return this; }
        public Builder checkInDate(LocalDate checkInDate) { instance.checkInDate = checkInDate; return this; }
        public Builder checkOutDate(LocalDate checkOutDate) { instance.checkOutDate = checkOutDate; return this; }
        public Builder adults(Integer adults) { instance.adults = adults; return this; }
        public Builder children(Integer children) { instance.children = children; return this; }
        public Builder bookingChannel(BookingChannel bookingChannel) { instance.bookingChannel = bookingChannel; return this; }
        public ReservationRequestDto build() { return instance; }
    }
}
