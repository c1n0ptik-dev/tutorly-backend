package com.example.Tutorly.exception;

import org.springframework.http.HttpStatus;

public class InvalidAccessToken extends AuthenticationException {
    public InvalidAccessToken(String message) {
        super(message, "INVALID_TOKEN", HttpStatus.UNAUTHORIZED);
    }
}
