package com.learning.birthday_remainder_application.payload.response;

import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseDto {

    private UUID id;
    private String name;
    private String message;
}
