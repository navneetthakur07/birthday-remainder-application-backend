package com.learning.birthday_remainder_application.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BirthdayRequestDto {

    @NotBlank // For String values we use NotBlank
    private String name;

    @NotNull // For Other than String we use NotNull
    private LocalDate dateOfBirth;

    @NotBlank
    private String relationship;

}
