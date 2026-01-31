package com.learning.birthday_remainder_application.facade;

import com.learning.birthday_remainder_application.payload.request.BirthdayRequestDto;
import com.learning.birthday_remainder_application.payload.response.BirthdayResponseDto;

public interface IBirthdayFacade {

    BirthdayResponseDto create(BirthdayRequestDto requestDto, String userEmail);
}
