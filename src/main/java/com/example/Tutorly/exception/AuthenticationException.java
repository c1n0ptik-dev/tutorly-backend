package com.example.Tutorly.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthenticationException extends RuntimeException {
    private String source;
    private HttpStatus status;

    public AuthenticationException(String message, String source, HttpStatus status) {
        super(message);
        this.source = source;
        this.status = status;
    }
}
