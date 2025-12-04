package com.learning.birthday_remainder_application.payload.response;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserResponse{

    private UUID id;
    private String name;
    private String email;
}
