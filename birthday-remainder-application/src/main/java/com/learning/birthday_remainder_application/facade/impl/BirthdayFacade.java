package com.learning.birthday_remainder_application.facade.impl;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.facade.IBirthdayFacade;
import com.learning.birthday_remainder_application.payload.request.BirthdayRequestDto;
import com.learning.birthday_remainder_application.payload.response.BirthdayResponseDto;
import com.learning.birthday_remainder_application.service.IBirthdayService;
import com.learning.birthday_remainder_application.transformer.BirthdayTransformer;
import org.springframework.stereotype.Component;

@Component
public class BirthdayFacade implements IBirthdayFacade {

    private final IBirthdayService birthdayService;
    private final BirthdayTransformer birthdayTransformer;

    BirthdayFacade(IBirthdayService birthdayService, BirthdayTransformer birthdayTransformer) {
        this.birthdayService = birthdayService;
        this.birthdayTransformer = birthdayTransformer;
    }

    @Override
    public BirthdayResponseDto create(BirthdayRequestDto requestDto, String userEmail) {

        // Step 1: Transform request dto to entity
        Birthday birthday = birthdayTransformer.transformDtoToEntity(requestDto);

        // Step 2: Send converted entity to repository for save operation
        Birthday savedBirthday = birthdayService.create(birthday, userEmail);

        // Step 3: Transform entity to response dto
        return birthdayTransformer.transformEntityToDto(savedBirthday);
    }
}
