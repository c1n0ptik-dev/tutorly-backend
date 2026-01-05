package com.example.Tutorly.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.Tutorly.dto.response.ExceptionResponseDTO;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailSendingException.class)
    public ResponseEntity<ExceptionResponseDTO> handleEmailSendingException(EmailSendingException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "EmailSendingException",
                "Failed to send email.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ImageStorageException.class)
    public ResponseEntity<ExceptionResponseDTO> handleImageStorageException(ImageStorageException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "ImageStorageException",
                "Failed to store image.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<ExceptionResponseDTO> handleInvalidFileException(InvalidFileException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "InvalidFileException",
                "Invalid file uploaded.");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ExceptionResponseDTO> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "UserAlreadyExistsException",
                "User with this email already exists.");
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handleUserNotFound(UserNotFoundException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "UserNotFoundException",
                "User not found.");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ExceptionResponseDTO> handleInvalidToken(InvalidTokenException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(LocalDateTime.now(),
                "InvalidTokenException",
                "Invalid email or password");
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionResponseDTO> handleBadCredentials(BadCredentialsException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(LocalDateTime.now(),
                "BadCredentialsException",
                "Invalid email or password");
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(ClassBookingException.class)
    public ResponseEntity<ExceptionResponseDTO> handleClassNotFound(ClassBookingException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(LocalDateTime.now(),
                "ClassBookingException",
                "Class is not availiable anymore.");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EventCreationException.class)
    public ResponseEntity<ExceptionResponseDTO> handleClassNotFound(EventCreationException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(LocalDateTime.now(),
                "EventCreationException",
                "Exception creating webhook stripe event.");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PaymentFailedException.class)
    public ResponseEntity<ExceptionResponseDTO> handleClassNotFound(PaymentFailedException ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(LocalDateTime.now(),
                "PaymentFailedException",
                "Payment failed");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO> handleAllExceptions(Exception ex) {
        ExceptionResponseDTO error = new ExceptionResponseDTO(
                LocalDateTime.now(),
                "exception",
                ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);

    }
    // @ExceptionHandler(InvalidAccessToken.class)
    // public ResponseEntity<ExceptionResponse> handleInvalidAccessToken() {
    // ExceptionResponse error
    // }
}
