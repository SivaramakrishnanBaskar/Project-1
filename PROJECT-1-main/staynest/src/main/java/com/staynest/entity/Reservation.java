package com.staynest.entity;

import com.staynest.enums.BookingChannel;
import com.staynest.enums.ReservationStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReservationID")
    private Integer reservationId;

    @ManyToOne
    @JoinColumn(name = "GuestID")
    private GuestProfile guest;

    @Column(name = "RoomTypeID")
    private Integer roomTypeId;

    @Column(name = "RatePlanID")
    private Integer ratePlanId;

    @Column(name = "CheckInDate")
    private LocalDate checkInDate;

    @Column(name = "CheckOutDate")
    private LocalDate checkOutDate;

    @Column(name = "Nights")
    private Integer nights;

    @Column(name = "Adults")
    private Integer adults;

    @Column(name = "Children")
    private Integer children;

    @Column(name = "TotalAmount")
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "BookingChannel")
    private BookingChannel bookingChannel;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private ReservationStatus status;

    public Reservation() {}

    public Integer getReservationId() { return this.reservationId; }
    public void setReservationId(Integer reservationId) { this.reservationId = reservationId; }
    public GuestProfile getGuest() { return this.guest; }
    public void setGuest(GuestProfile guest) { this.guest = guest; }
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
        private final Reservation instance = new Reservation();
        public Builder reservationId(Integer reservationId) { instance.reservationId = reservationId; return this; }
        public Builder guest(GuestProfile guest) { instance.guest = guest; return this; }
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
        public Reservation build() { return instance; }
    }
}
