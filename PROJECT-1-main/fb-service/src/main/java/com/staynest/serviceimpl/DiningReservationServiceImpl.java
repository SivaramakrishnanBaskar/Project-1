package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.DiningReservationRequestDto;
import com.staynest.dto.response.DiningReservationResponseDto;
import com.staynest.entity.DiningReservation;
import com.staynest.enums.DiningResStatus;
import com.staynest.repository.DiningReservationRepository;
import com.staynest.service.DiningReservationService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DiningReservationServiceImpl implements DiningReservationService {
    private static final Logger log = LoggerFactory.getLogger(DiningReservationServiceImpl.class);

    private final DiningReservationRepository diningRepo;

    private DiningReservationResponseDto toDto(DiningReservation d) {
        return DiningReservationResponseDto.builder()
                .diningResId(d.getDiningResId()).guestId(d.getGuestId()).stayId(d.getStayId())
                .restaurantOutlet(d.getRestaurantOutlet()).date(d.getDate()).time(d.getTime())
                .covers(d.getCovers()).status(d.getStatus()).build();
    }


    public DiningReservationServiceImpl(DiningReservationRepository diningRepo) {
        this.diningRepo = diningRepo;
    }
    @Override
    public DiningReservationResponseDto createReservation(DiningReservationRequestDto dto) {
        log.info("Creating dining reservation for guestId={}", dto.getGuestId());
        DiningReservation d = DiningReservation.builder().guestId(dto.getGuestId()).stayId(dto.getStayId())
                .restaurantOutlet(dto.getRestaurantOutlet()).date(dto.getDate()).time(dto.getTime())
                .covers(dto.getCovers()).status(DiningResStatus.CONFIRMED).build();
        return toDto(diningRepo.save(d));
    }

    @Override
    public List<DiningReservationResponseDto> getByGuest(Integer guestId) {
        return diningRepo.findByGuestId(guestId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<DiningReservationResponseDto> getReservationsByDate(LocalDate date) {
        return diningRepo.findByDate(date).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public DiningReservationResponseDto updateReservationStatus(Integer id, DiningResStatus status) {
        DiningReservation d = diningRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dining reservation not found: " + id));
        d.setStatus(status);
        return toDto(diningRepo.save(d));
    }
}
