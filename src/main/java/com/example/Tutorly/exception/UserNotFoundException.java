package com.example.Tutorly.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String email){
    super("User was not found: " + email);
    }
}
