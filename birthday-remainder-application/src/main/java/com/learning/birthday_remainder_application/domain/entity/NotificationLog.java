package com.learning.birthday_remainder_application.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity(
        name = "notification_logs"
)
/*
 * Why unique constraints is used
 * Add a unique constraint to enforce idempotency at DB level.
 * This prevents duplicate emails even if scheduler runs twice.
 */
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"birthday_id","notificationYear"}
        )
)
public class NotificationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "birthday_id", nullable = false)
    private Birthday birthday;

    @Column(name ="notificationYear", nullable = false)
    private Integer notificationYear; // ensures one reminder per year

    @Column(name = "status", nullable = false)
    private String status; // SENT, FAILED

    @Column(name = "sent_at")
    private LocalDateTime sentAt; // Audit trail
}
