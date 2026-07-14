package com.staynest.repository;

import com.staynest.entity.Notification;
import com.staynest.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    List<Notification> findByUserId(Integer userId);
    List<Notification> findByUserIdAndStatus(Integer userId, NotificationStatus status);
    long countByUserIdAndStatus(Integer userId, NotificationStatus status);
}
