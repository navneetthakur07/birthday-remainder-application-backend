package com.learning.birthday_remainder_application.transformer;

import com.learning.birthday_remainder_application.domain.entity.Birthday;
import com.learning.birthday_remainder_application.payload.request.BirthdayRequestDto;
import com.learning.birthday_remainder_application.payload.response.BirthdayResponseDto;
import org.springframework.stereotype.Component;

@Component
public class BirthdayTransformer {

    public BirthdayResponseDto transformEntityToDto (Birthday birthday) {
        if(birthday == null) {
            return BirthdayResponseDto.builder().build();
        }

        return BirthdayResponseDto.builder()
                .name(birthday.getName())
                .dateOfBirth(birthday.getDateOfBirth())
                .relationship(birthday.getRelationship())
                .build();
    }

    public Birthday transformDtoToEntity(BirthdayRequestDto requestDto) {
        if(requestDto == null) {
            return Birthday.builder().build();
        }

        return Birthday.builder()
                .name(requestDto.getName())
                .dateOfBirth(requestDto.getDateOfBirth())
                .relationship(requestDto.getRelationship())
                .build();
    }
}
