package com.example.Tutorly.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

import com.example.Tutorly.service.interfaces.IEmailService;

import org.thymeleaf.context.Context;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService implements IEmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Value("${spring.mail.username}")
    private String sender;

    @Override
    public void sendEmail(String toEmail, String subject, String template) throws MessagingException{
        Context context = new Context();

        String htmlBody = templateEngine.process(template, context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "utf-8");

        helper.setText(htmlBody, true); 
        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setFrom(sender);

        mailSender.send(message);
        System.out.println("Email sent");;
    }
}
