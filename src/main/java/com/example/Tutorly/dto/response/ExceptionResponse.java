package com.example.Tutorly.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ExceptionResponse {
    public LocalDateTime date;
    public String details;
    public String additional;
}
