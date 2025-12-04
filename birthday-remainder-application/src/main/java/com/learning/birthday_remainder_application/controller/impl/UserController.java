package com.learning.birthday_remainder_application.controller.impl;

import com.learning.birthday_remainder_application.controller.IUserController;
import com.learning.birthday_remainder_application.payload.request.UserRequestDto;
import com.learning.birthday_remainder_application.payload.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements IUserController {

    @Override
    public ResponseEntity<UserResponse> createUser(UserRequestDto userRequestDto) {
        return null;
    }
}
