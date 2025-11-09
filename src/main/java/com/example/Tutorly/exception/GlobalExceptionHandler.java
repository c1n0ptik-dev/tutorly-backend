package com.example.Tutorly.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.Tutorly.dto.response.ExceptionResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailSendingException.class)
    public ResponseEntity<ExceptionResponse> handleEmailSendingException(EmailSendingException ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "Failed to send email.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ImageStorageException.class)
    public ResponseEntity<ExceptionResponse> handleImageStorageException(ImageStorageException ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "Failed to store image.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<ExceptionResponse> handleInvalidFileException(InvalidFileException ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "Invalid file uploaded.");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ExceptionResponse> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "User with this email already exists.");
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleUserNotFound(UserNotFoundException ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "User not found.");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleAllExceptions(Exception ex) {
        ExceptionResponse error = new ExceptionResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "An unexpected error occurred.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
