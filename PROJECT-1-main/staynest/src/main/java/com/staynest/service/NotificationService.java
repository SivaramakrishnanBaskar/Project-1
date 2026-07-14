package com.staynest.service;

import com.staynest.dto.request.NotificationRequestDto;
import com.staynest.dto.response.NotificationResponseDto;
import java.util.List;

public interface NotificationService {
    NotificationResponseDto sendNotification(NotificationRequestDto dto);
    List<NotificationResponseDto> getByUser(Integer userId);
    List<NotificationResponseDto> getUnreadByUser(Integer userId);
    NotificationResponseDto markAsRead(Integer id);
    int markAllAsRead(Integer userId);
    long getUnreadCount(Integer userId);
}
