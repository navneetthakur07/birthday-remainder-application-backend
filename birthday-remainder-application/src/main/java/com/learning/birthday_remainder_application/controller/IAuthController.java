package com.learning.birthday_remainder_application.controller;

import com.learning.birthday_remainder_application.payload.request.LoginRequest;
import com.learning.birthday_remainder_application.payload.request.RegisterRequest;
import com.learning.birthday_remainder_application.payload.response.AuthResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/auth")
public interface IAuthController {

    @PostMapping("/register")
    ResponseEntity<Void> register(RegisterRequest request);

    @PostMapping("/login")
    ResponseEntity<?> login(LoginRequest request);
}
