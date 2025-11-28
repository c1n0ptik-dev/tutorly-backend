package com.example.Tutorly.service.notifications;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.exception.EmailSendingException;

import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class TutorNotificationService {
    private final EmailService emailService;

    @Async
    public CompletableFuture<Void> sendSignUpEmail(TutorSignUpAuthRequest request) {
        try {
            emailService.sendEmail(request.getEmail(),
                    "Welcome! Your Tutor Account Is Pending Verification",
                    "pending-verification-email");
            return CompletableFuture.completedFuture(null);
        } catch (MessagingException ex) {

            log.error("Error sending email to ", request.getEmail(), ex);
            return CompletableFuture.failedFuture(new EmailSendingException(request.getEmail()));
        }
    }

    @Async
    public CompletableFuture<Void> sendRegistrationCompletedEmail(Tutor tutor) {
        try {
            emailService.sendEmail(tutor.getEmail(), "Welcome! Your Tutor Account Is Verified",
                    "approved-verification-email");
            return CompletableFuture.completedFuture(null);
        } catch (MessagingException ex) {
            log.error("Error sending email to ");
            return CompletableFuture.failedFuture(new EmailSendingException("email"));
        }
    }
}
