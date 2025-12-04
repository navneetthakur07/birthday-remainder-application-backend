package com.learning.birthday_remainder_application.controller;

import com.learning.birthday_remainder_application.payload.request.UserRequestDto;
import com.learning.birthday_remainder_application.payload.response.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/v1/api/users")
public interface IUserController {

    @PostMapping()
    ResponseEntity<UserResponse> createUser (@Valid @RequestBody UserRequestDto userRequestDto);
}
