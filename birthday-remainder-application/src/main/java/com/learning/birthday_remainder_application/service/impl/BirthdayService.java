package com.learning.birthday_remainder_application.service.impl;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.domain.entity.User;
import com.learning.birthday_remainder_application.domain.repository.IBirthdayRepository;
import com.learning.birthday_remainder_application.domain.repository.IUserRepository;
import com.learning.birthday_remainder_application.payload.request.BirthdayRequestDto;
import com.learning.birthday_remainder_application.payload.response.BirthdayResponseDto;
import com.learning.birthday_remainder_application.service.IBirthdayService;
import org.springframework.stereotype.Service;

@Service
public class BirthdayService implements IBirthdayService {

    private final IBirthdayRepository birthdayRepository;
    private final IUserRepository userRepository;

    BirthdayService(IBirthdayRepository birthdayRepository,
                    IUserRepository userRepository) {
        this.birthdayRepository = birthdayRepository;
        this.userRepository = userRepository;
    }
    @Override
    public Birthday create(Birthday birthday, String userEmail) {

        User user = userRepository.findByEmail(userEmail).orElseThrow(
                ()-> new RuntimeException("User not found by given email")
        );

        return birthdayRepository.save(birthday);
    }
}
