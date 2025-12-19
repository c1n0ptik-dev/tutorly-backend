package com.example.Tutorly.service.mapper;


import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfullDTO;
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

    public PaymentSuccessfullDTO toPaymentSuccessfullDTO(Class model){
        Tutor tutor = tutorService.findById(model.getTutor().getId());
        return PaymentSuccessfullDTO.builder().id(model.getId()).date(model.getDate()).
                lessonType(model.getLessonType()).tutorName(tutor.getFullName()).
                startTime(model.getStartTime()).build();
    }
}
