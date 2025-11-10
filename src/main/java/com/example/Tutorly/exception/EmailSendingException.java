package com.example.Tutorly.exception;

public class EmailSendingException extends RuntimeException {
    public EmailSendingException(String email){
        super("Cannot send the email to: " + email);
    }

}
