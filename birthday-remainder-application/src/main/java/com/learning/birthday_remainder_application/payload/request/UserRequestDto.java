package com.learning.birthday_remainder_application.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserRequestDto {

    @NotNull(message = "Name cannot be null")
    private String name;

    @Email
    @NotBlank(message = "email cannot be empty")
    private String email;

    @NotEmpty(message = "password must be empty")
    private String password;
}
