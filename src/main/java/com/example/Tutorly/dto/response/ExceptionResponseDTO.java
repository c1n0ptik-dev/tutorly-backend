package com.example.Tutorly.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ExceptionResponseDTO {
    public LocalDateTime date;
    public String error;
    public String additional;
}
