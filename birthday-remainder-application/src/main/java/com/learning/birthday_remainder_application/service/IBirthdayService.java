package com.learning.birthday_remainder_application.service;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.payload.request.BirthdayRequestDto;

public interface IBirthdayService {

    Birthday create(Birthday entity, String userEmail);
}
