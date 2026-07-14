package com.staynest.dto.response;

import com.staynest.enums.StayStatus;
import java.time.LocalDateTime;

public class StayRecordResponseDto {
    private Integer stayId;
    private Integer reservationId;
    private Integer guestId;
    private Integer assignedRoomId;
    private LocalDateTime actualCheckIn;
    private LocalDateTime actualCheckOut;
    private Double folioBalance;
    private StayStatus status;

    public StayRecordResponseDto() {}

    public Integer getStayId() { return this.stayId; }
    public void setStayId(Integer stayId) { this.stayId = stayId; }
    public Integer getReservationId() { return this.reservationId; }
    public void setReservationId(Integer reservationId) { this.reservationId = reservationId; }
    public Integer getGuestId() { return this.guestId; }
    public void setGuestId(Integer guestId) { this.guestId = guestId; }
    public Integer getAssignedRoomId() { return this.assignedRoomId; }
    public void setAssignedRoomId(Integer assignedRoomId) { this.assignedRoomId = assignedRoomId; }
    public LocalDateTime getActualCheckIn() { return this.actualCheckIn; }
    public void setActualCheckIn(LocalDateTime actualCheckIn) { this.actualCheckIn = actualCheckIn; }
    public LocalDateTime getActualCheckOut() { return this.actualCheckOut; }
    public void setActualCheckOut(LocalDateTime actualCheckOut) { this.actualCheckOut = actualCheckOut; }
    public Double getFolioBalance() { return this.folioBalance; }
    public void setFolioBalance(Double folioBalance) { this.folioBalance = folioBalance; }
    public StayStatus getStatus() { return this.status; }
    public void setStatus(StayStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final StayRecordResponseDto instance = new StayRecordResponseDto();
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder reservationId(Integer reservationId) { instance.reservationId = reservationId; return this; }
        public Builder guestId(Integer guestId) { instance.guestId = guestId; return this; }
        public Builder assignedRoomId(Integer assignedRoomId) { instance.assignedRoomId = assignedRoomId; return this; }
        public Builder actualCheckIn(LocalDateTime actualCheckIn) { instance.actualCheckIn = actualCheckIn; return this; }
        public Builder actualCheckOut(LocalDateTime actualCheckOut) { instance.actualCheckOut = actualCheckOut; return this; }
        public Builder folioBalance(Double folioBalance) { instance.folioBalance = folioBalance; return this; }
        public Builder status(StayStatus status) { instance.status = status; return this; }
        public StayRecordResponseDto build() { return instance; }
    }
}
