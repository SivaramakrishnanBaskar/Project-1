package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.ReservationRequestDto;
import com.staynest.dto.response.ReservationResponseDto;
import com.staynest.entity.GuestProfile;
import com.staynest.entity.Reservation;
import com.staynest.enums.ReservationStatus;
import com.staynest.repository.GuestProfileRepository;
import com.staynest.repository.RatePlanRepository;
import com.staynest.repository.RoomTypeRepository;
import com.staynest.repository.ReservationRepository;
import com.staynest.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements ReservationService {
    private static final Logger log = LoggerFactory.getLogger(ReservationServiceImpl.class);

    private final ReservationRepository reservationRepository;
    private final GuestProfileRepository guestProfileRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final RatePlanRepository ratePlanRepository;

    private ReservationResponseDto toDto(Reservation r) {
        return ReservationResponseDto.builder()
                .reservationId(r.getReservationId())
                .guestId(r.getGuest().getGuestId())
                .guestName(r.getGuest().getName())
                .roomTypeId(r.getRoomTypeId()).ratePlanId(r.getRatePlanId())
                .checkInDate(r.getCheckInDate()).checkOutDate(r.getCheckOutDate())
                .nights(r.getNights()).adults(r.getAdults()).children(r.getChildren())
                .totalAmount(r.getTotalAmount()).bookingChannel(r.getBookingChannel())
                .status(r.getStatus()).build();
    }


    public ReservationServiceImpl(ReservationRepository reservationRepository, GuestProfileRepository guestProfileRepository, RoomTypeRepository roomTypeRepository, RatePlanRepository ratePlanRepository) {
        this.reservationRepository = reservationRepository;
        this.guestProfileRepository = guestProfileRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.ratePlanRepository = ratePlanRepository;
    }
    @Override
    @Transactional
    public ReservationResponseDto createReservation(ReservationRequestDto dto) {
        log.info("Creating reservation for guestId={}", dto.getGuestId());
        GuestProfile guest = guestProfileRepository.findById(dto.getGuestId())
                .orElseThrow(() -> new BadRequestException("Guest not found: " + dto.getGuestId()));
        if (!roomTypeRepository.existsById(dto.getRoomTypeId()))
            throw new BadRequestException("Invalid roomTypeId: " + dto.getRoomTypeId());
        if (!ratePlanRepository.existsById(dto.getRatePlanId()))
            throw new BadRequestException("Invalid ratePlanId: " + dto.getRatePlanId());

        long nights = dto.getCheckInDate().until(dto.getCheckOutDate()).getDays();
        double pricePerNight = ratePlanRepository.findById(dto.getRatePlanId()).get().getPricePerNight();
        double total = nights * pricePerNight;

        Reservation r = Reservation.builder().guest(guest)
                .roomTypeId(dto.getRoomTypeId()).ratePlanId(dto.getRatePlanId())
                .checkInDate(dto.getCheckInDate()).checkOutDate(dto.getCheckOutDate())
                .nights((int) nights).adults(dto.getAdults()).children(dto.getChildren())
                .totalAmount(total).bookingChannel(dto.getBookingChannel())
                .status(ReservationStatus.CONFIRMED).build();
        return toDto(reservationRepository.save(r));
    }

    @Override
    public ReservationResponseDto getReservationById(Integer id) {
        return toDto(reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found: " + id)));
    }

    @Override
    public List<ReservationResponseDto> getReservationsByGuest(Integer guestId) {
        return reservationRepository.findByGuest_GuestId(guestId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponseDto> getByStatus(ReservationStatus status) {
        return reservationRepository.findByStatus(status).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ReservationResponseDto cancelReservation(Integer id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found: " + id));
        if (r.getStatus() == ReservationStatus.CHECKEDIN)
            throw new BadRequestException("Cannot cancel a checked-in reservation");
        log.info("Cancelling reservationId={}", id);
        r.setStatus(ReservationStatus.CANCELLED);
        return toDto(reservationRepository.save(r));
    }

    @Override
    public ReservationResponseDto updateReservationStatus(Integer id, ReservationStatus status) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found: " + id));
        r.setStatus(status);
        return toDto(reservationRepository.save(r));
    }

    @Override
    public List<ReservationResponseDto> getUpcomingReservations(LocalDate date) {
        return reservationRepository.findByCheckInDateBetween(date, date.plusDays(30))
                .stream().map(this::toDto).collect(Collectors.toList());
    }
}
