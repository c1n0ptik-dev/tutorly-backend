package com.example.Tutorly.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.Tutorly.enums.ClassStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentBookingCardDTO {
    private Long id;
    private String tutorName;
    private String photoUrl;
    private String subject;
    private String meetingLink;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate date;
    @JsonFormat(pattern = "hh:mm a")
    private LocalDateTime time;
    private int durationMinutes;
    private ClassStatus status;
    private double price;
    private String notes;

}

// id: 4,
// tutorName: "Sarah Johnson",
// tutorAvatar: "/placeholder.svg?height=80&width=80",
// subject: "English Conversation",
// date: "2026-01-08",
// time: "10:00 AM",
// duration: "60 min",
// status: "completed",
// price: "$25",
// rating: 5,
// review: "Great lesson! Very helpful and patient.",