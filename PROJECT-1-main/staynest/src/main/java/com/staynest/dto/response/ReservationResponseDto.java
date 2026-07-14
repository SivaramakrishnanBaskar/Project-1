package com.staynest.dto.response;

import com.staynest.enums.BookingChannel;
import com.staynest.enums.ReservationStatus;
import java.time.LocalDate;

public class ReservationResponseDto {
    private Integer reservationId;
    private Integer guestId;
    private String guestName;
    private Integer roomTypeId;
    private Integer ratePlanId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer nights;
    private Integer adults;
    private Integer children;
    private Double totalAmount;
    private BookingChannel bookingChannel;
    private ReservationStatus status;

    public ReservationResponseDto() {}

    public Integer getReservationId() { return this.reservationId; }
    public void setReservationId(Integer reservationId) { this.reservationId = reservationId; }
    public Integer getGuestId() { return this.guestId; }
    public void setGuestId(Integer guestId) { this.guestId = guestId; }
    public String getGuestName() { return this.guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public Integer getRoomTypeId() { return this.roomTypeId; }
    public void setRoomTypeId(Integer roomTypeId) { this.roomTypeId = roomTypeId; }
    public Integer getRatePlanId() { return this.ratePlanId; }
    public void setRatePlanId(Integer ratePlanId) { this.ratePlanId = ratePlanId; }
    public LocalDate getCheckInDate() { return this.checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
    public LocalDate getCheckOutDate() { return this.checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
    public Integer getNights() { return this.nights; }
    public void setNights(Integer nights) { this.nights = nights; }
    public Integer getAdults() { return this.adults; }
    public void setAdults(Integer adults) { this.adults = adults; }
    public Integer getChildren() { return this.children; }
    public void setChildren(Integer children) { this.children = children; }
    public Double getTotalAmount() { return this.totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public BookingChannel getBookingChannel() { return this.bookingChannel; }
    public void setBookingChannel(BookingChannel bookingChannel) { this.bookingChannel = bookingChannel; }
    public ReservationStatus getStatus() { return this.status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ReservationResponseDto instance = new ReservationResponseDto();
        public Builder reservationId(Integer reservationId) { instance.reservationId = reservationId; return this; }
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder guestName(String guestName) { instance.guestName = guestName; return this; }
        public Builder roomTypeId(Integer roomTypeId) { instance.roomTypeId = roomTypeId; return this; }
        public Builder ratePlanId(Integer ratePlanId) { instance.ratePlanId = ratePlanId; return this; }
        public Builder checkInDate(LocalDate checkInDate) { instance.checkInDate = checkInDate; return this; }
        public Builder checkOutDate(LocalDate checkOutDate) { instance.checkOutDate = checkOutDate; return this; }
        public Builder nights(Integer nights) { instance.nights = nights; return this; }
        public Builder adults(Integer adults) { instance.adults = adults; return this; }
        public Builder children(Integer children) { instance.children = children; return this; }
        public Builder totalAmount(Double totalAmount) { instance.totalAmount = totalAmount; return this; }
        public Builder bookingChannel(BookingChannel bookingChannel) { instance.bookingChannel = bookingChannel; return this; }
        public Builder status(ReservationStatus status) { instance.status = status; return this; }
        public ReservationResponseDto build() { return instance; }
    }
}
