package com.example.Tutorly.service.interfaces;

import jakarta.mail.MessagingException;

public interface IEmailService {

    void sendEmail(String toEmail, String subject, String template) throws MessagingException;

}