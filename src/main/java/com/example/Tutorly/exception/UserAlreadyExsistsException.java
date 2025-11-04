package com.example.Tutorly.exception;

public class UserAlreadyExsistsException extends RuntimeException{
    public UserAlreadyExsistsException(String email){
        super("User with " + email + " already exists.");
    }
}
