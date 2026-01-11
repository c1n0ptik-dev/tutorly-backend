package com.example.Tutorly.service.mapper;

import java.time.Duration;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfulDTO;
import com.example.Tutorly.dto.StudentBookingCardDTO;
import com.example.Tutorly.service.core.TutorService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassMapper {
    private final TutorService tutorService;

    public ClassDTO toDTO(Class model) {
        if (model == null) {
            return null;
        }

        return ClassDTO.builder().id(model.getId()).tutorId(model.getTutor().getId())
                .startTime(model.getStartTime()).endTime(model.getEndTime()).price(model.getPrice())
                .status(model.getStatus()).lessonType(model.getLessonType())
                .date(model.getDate()).notes(model.getNotes()).meetingLink(model.getMeetingLink()).build();
    }

    public PaymentSuccessfulDTO toPaymentSuccessfullDTO(Class model) {
        Tutor tutor = tutorService.findById(model.getTutor().getId());
        return PaymentSuccessfulDTO.builder().id(model.getId()).date(model.getDate()).lessonType(model.getLessonType())
                .tutorName(tutor.getFullName()).startTime(model.getStartTime()).build();
    }

    public StudentBookingCardDTO toStudentBookingCardDTO(Class domain) {
        Duration duration = Duration.between(domain.getStartTime(), domain.getEndTime());
        int durationMins = (int) duration.toMinutes();

        return StudentBookingCardDTO.builder().id(domain.getId()).tutorName(domain.getTutor().getFullName())
                .photoUrl(domain.getTutor().getPhotoUrl()).subject(domain.getLessonType()).date(domain.getDate())
                .time(domain.getStartTime()).durationMinutes(
                        durationMins)
                .status(domain.getStatus())
                .price(domain.getPrice()).notes(domain.getNotes()).meetingLink(domain.getMeetingLink()).build();
    }
}

// private Long id;
// private String tutorName;
// private String photoUrl;
// private String subject;
// private LocalDate date;
// private LocalDateTime time;
// private int durationMinutes;
// private String status;
// private double price;
// private int rating;
// private String review;