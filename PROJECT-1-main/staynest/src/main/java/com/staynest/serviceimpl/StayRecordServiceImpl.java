package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.FolioItemRequestDto;
import com.staynest.dto.response.FolioItemResponseDto;
import com.staynest.dto.response.StayRecordResponseDto;
import com.staynest.entity.FolioItem;
import com.staynest.entity.Room;
import com.staynest.entity.StayRecord;
import com.staynest.enums.ReservationStatus;
import com.staynest.enums.RoomStatus;
import com.staynest.enums.StayStatus;
import com.staynest.repository.*;
import com.staynest.service.StayRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StayRecordServiceImpl implements StayRecordService {
    private static final Logger log = LoggerFactory.getLogger(StayRecordServiceImpl.class);

    private final StayRecordRepository stayRecordRepository;
    private final FolioItemRepository folioItemRepository;
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;

    private StayRecordResponseDto toDto(StayRecord s) {
        return StayRecordResponseDto.builder()
                .stayId(s.getStayId()).reservationId(s.getReservationId())
                .guestId(s.getGuestId()).assignedRoomId(s.getAssignedRoomId())
                .actualCheckIn(s.getActualCheckIn()).actualCheckOut(s.getActualCheckOut())
                .folioBalance(s.getFolioBalance()).status(s.getStatus()).build();
    }

    private FolioItemResponseDto toFolioDto(FolioItem f) {
        return FolioItemResponseDto.builder()
                .folioItemId(f.getFolioItemId()).stayId(f.getStayRecord().getStayId())
                .chargeType(f.getChargeType()).description(f.getDescription())
                .amount(f.getAmount()).postedDate(f.getPostedDate()).postedBy(f.getPostedBy()).build();
    }


    public StayRecordServiceImpl(StayRecordRepository stayRecordRepository, FolioItemRepository folioItemRepository, RoomRepository roomRepository, ReservationRepository reservationRepository) {
        this.stayRecordRepository = stayRecordRepository;
        this.folioItemRepository = folioItemRepository;
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
    }
    @Override
    @Transactional
    public StayRecordResponseDto checkIn(Integer reservationId, Integer roomId) {
        log.info("Check-in for reservationId={} roomId={}", reservationId, roomId);
        if (stayRecordRepository.findByReservationId(reservationId).isPresent())
            throw new BadRequestException("Already checked in for reservationId: " + reservationId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + roomId));
        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found: " + reservationId));

        room.setStatus(RoomStatus.OCCUPIED);
        roomRepository.save(room);
        reservation.setStatus(ReservationStatus.CHECKEDIN);
        reservationRepository.save(reservation);

        StayRecord stay = StayRecord.builder()
                .reservationId(reservationId).guestId(reservation.getGuest().getGuestId())
                .assignedRoomId(roomId).actualCheckIn(LocalDateTime.now())
                .folioBalance(0.0).status(StayStatus.ACTIVE).build();
        return toDto(stayRecordRepository.save(stay));
    }

    @Override
    @Transactional
    public FolioItemResponseDto postFolioItem(Integer stayId, FolioItemRequestDto dto) {
        StayRecord stay = stayRecordRepository.findById(stayId)
                .orElseThrow(() -> new ResourceNotFoundException("Stay not found: " + stayId));
        FolioItem item = FolioItem.builder().stayRecord(stay)
                .chargeType(dto.getChargeType()).description(dto.getDescription())
                .amount(dto.getAmount()).postedBy(dto.getPostedBy()).build();
        FolioItem saved = folioItemRepository.save(item);
        double newBalance = stay.getFolioBalance() + dto.getAmount();
        stay.setFolioBalance(newBalance);
        stayRecordRepository.save(stay);
        return toFolioDto(saved);
    }

    @Override
    @Transactional
    public StayRecordResponseDto checkOut(Integer stayId) {
        log.info("Check-out for stayId={}", stayId);
        StayRecord stay = stayRecordRepository.findById(stayId)
                .orElseThrow(() -> new ResourceNotFoundException("Stay not found: " + stayId));
        double total = folioItemRepository.findByStayRecord_StayId(stayId)
                .stream().mapToDouble(FolioItem::getAmount).sum();
        stay.setFolioBalance(total);
        stay.setActualCheckOut(LocalDateTime.now());
        stay.setStatus(StayStatus.CHECKEDOUT);

        Room room = roomRepository.findById(stay.getAssignedRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        room.setStatus(RoomStatus.AVAILABLE);
        roomRepository.save(room);

        reservationRepository.findById(stay.getReservationId()).ifPresent(r -> {
            r.setStatus(ReservationStatus.CHECKEDOUT);
            reservationRepository.save(r);
        });
        return toDto(stayRecordRepository.save(stay));
    }

    @Override
    public StayRecordResponseDto getStayById(Integer id) {
        return toDto(stayRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stay not found: " + id)));
    }

    @Override
    public List<StayRecordResponseDto> getStaysByGuest(Integer guestId) {
        return stayRecordRepository.findByGuestId(guestId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<FolioItemResponseDto> getFolioItems(Integer stayId) {
        return folioItemRepository.findByStayRecord_StayId(stayId).stream().map(this::toFolioDto).collect(Collectors.toList());
    }
}
