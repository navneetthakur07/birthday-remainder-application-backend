package com.learning.birthday_remainder_application.domain.repository;

import com.learning.birthday_remainder_application.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IUserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
}
