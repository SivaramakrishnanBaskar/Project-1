package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.NotificationRequestDto;
import com.staynest.dto.response.NotificationResponseDto;
import com.staynest.entity.Notification;
import com.staynest.enums.NotificationStatus;
import com.staynest.repository.NotificationRepository;
import com.staynest.service.NotificationService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private final NotificationRepository notificationRepository;

    private NotificationResponseDto toDto(Notification n) {
        return NotificationResponseDto.builder()
                .notificationId(n.getNotificationId()).userId(n.getUserId()).message(n.getMessage())
                .category(n.getCategory()).status(n.getStatus()).createdDate(n.getCreatedDate()).build();
    }


    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
    @Override
    public NotificationResponseDto sendNotification(NotificationRequestDto dto) {
        log.info("Sending notification to userId={}", dto.getUserId());
        Notification n = Notification.builder().userId(dto.getUserId()).message(dto.getMessage())
                .category(dto.getCategory()).status(NotificationStatus.UNREAD).build();
        return toDto(notificationRepository.save(n));
    }

    @Override
    public List<NotificationResponseDto> getByUser(Integer userId) {
        return notificationRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponseDto> getUnreadByUser(Integer userId) {
        return notificationRepository.findByUserIdAndStatus(userId, NotificationStatus.UNREAD)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public NotificationResponseDto markAsRead(Integer id) {
        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found: " + id));
        n.setStatus(NotificationStatus.READ);
        return toDto(notificationRepository.save(n));
    }

    @Override
    public int markAllAsRead(Integer userId) {
        List<Notification> unread = notificationRepository.findByUserIdAndStatus(userId, NotificationStatus.UNREAD);
        unread.forEach(n -> n.setStatus(NotificationStatus.READ));
        notificationRepository.saveAll(unread);
        return unread.size();
    }

    @Override
    public long getUnreadCount(Integer userId) {
        return notificationRepository.countByUserIdAndStatus(userId, NotificationStatus.UNREAD);
    }
}
