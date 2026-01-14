package com.learning.birthday_remainder_application.payload.request;

public record RegisterRequest(String name, String email, String password, String timeZone) {}
