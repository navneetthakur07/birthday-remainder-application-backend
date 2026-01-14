package com.learning.birthday_remainder_application.scheduler;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.domain.entity.NotificationLog;
import com.learning.birthday_remainder_application.domain.entity.User;
import com.learning.birthday_remainder_application.domain.repository.IBirthdayRepository;
import com.learning.birthday_remainder_application.domain.repository.INotificationLogRepository;
import com.learning.birthday_remainder_application.domain.repository.IUserRepository;
import com.learning.birthday_remainder_application.enumm.NotificationStatus;
import com.learning.birthday_remainder_application.service.MailService;
import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

@Component
public class BirthdayRemainderScheduler {

    private final IUserRepository userRepository;
    private final IBirthdayRepository birthdayRepository;
    private final INotificationLogRepository notificationLogRepository;
    private final MailService mailService;

    public BirthdayRemainderScheduler(IUserRepository userRepository, IBirthdayRepository birthdayRepository,
                                      INotificationLogRepository notificationLogRepository,
                                      MailService mailService) {
        this.birthdayRepository = birthdayRepository;
        this.userRepository = userRepository;
        this.notificationLogRepository = notificationLogRepository;
        this.mailService = mailService;
    }

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void processBirthdayReminders() {

        ZonedDateTime systemNow = ZonedDateTime.now(ZoneId.systemDefault());

        List<Birthday> birthdays =
                birthdayRepository.findBirthdaysOnMonthAndDay(
                        systemNow.plusDays(1).getMonthValue(),
                        systemNow.plusDays(1).getDayOfMonth()
                );

        for (Birthday birthday : birthdays) {

            User user = birthday.getUser();
            ZoneId userZone = ZoneId.of(user.getTimeZone());
            ZonedDateTime userNow = systemNow.withZoneSameInstant(userZone);

            if (userNow.getHour() != 23 || userNow.getMinute() != 50) {
                continue;
            }

            int year = userNow.plusDays(1).getYear();

            boolean alreadySent =
                    notificationLogRepository
                            .existsByBirthdayIdAndNotificationYear(
                                    birthday.getId(), year
                            );

            if (alreadySent) {
                continue;
            }

            sendAndPersist(user, birthday, year);
        }
    }

    private void sendAndPersist(User user, Birthday birthday, int year) {
        try {
            mailService.sendBirthdayReminder(
                    user.getEmail(),
                    birthday.getName(),
                    birthday.getRelationship()
            );

            notificationLogRepository.save(
                    NotificationLog.builder()
                            .user(user)
                            .birthday(birthday)
                            .notificationYear(year)
                            .status("SENT")
                            .sentAt(LocalDateTime.now())
                            .build()
            );
        } catch (Exception ex) {
            notificationLogRepository.save(
                    NotificationLog.builder()
                            .user(user)
                            .birthday(birthday)
                            .notificationYear(year)
                            .status("FAILED")
                            .sentAt(LocalDateTime.now())
                            .build()
            );
        }
    }




}
