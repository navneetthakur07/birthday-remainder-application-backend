package com.learning.birthday_remainder_application.domain.repository;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.payload.response.BirthdayResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IBirthdayRepository extends JpaRepository<Birthday, UUID> {

    @Query("""
            Select b
            from birthdays b
            join fetch b.user u
            where extract(month from b.dateOfBirth) = :month
                and extract(day from b.dateOfBirth) = :day
            """)
    List<Birthday> findBirthdaysOnMonthAndDay(
            @Param("month") int month,
            @Param("day") int day
    );

    List<Birthday> findByUserId(UUID userId);

    Optional<Birthday> findByIdAndUserId(UUID id, UUID userId);
}
