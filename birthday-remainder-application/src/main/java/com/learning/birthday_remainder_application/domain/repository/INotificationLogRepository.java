package com.learning.birthday_remainder_application.domain.repository;

import com.learning.birthday_remainder_application.domain.entity.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface INotificationLogRepository extends JpaRepository<NotificationLog, UUID> {
    Boolean existsByBirthdayIdAndNotificationYear(
            UUID birthdayId,
            Integer notificationYear
    );
}
