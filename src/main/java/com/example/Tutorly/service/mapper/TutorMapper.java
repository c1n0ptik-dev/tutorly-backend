package com.example.Tutorly.service.mapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.model.Tutor;

@Component
public class TutorMapper {

    public Tutor toTutor(TutorSignUpAuthRequest tutor) {
        return Tutor.builder().fullName(tutor.getFullName()).email(tutor.getEmail()).password(tutor.getPassword())
                .level(tutor.getLevel()).build();
    }

    public TutorDTO toTutorDTO(Tutor tutor) {
        return TutorDTO.builder()
                .id(tutor.getId())
                .fullName(tutor.getFullName())
                .email(tutor.getEmail()) 
                .photoUrl(tutor.getPhotoUrl())
                .description(tutor.getDescription())
                .level(tutor.getLevel())
                .location(tutor.getLocation())
                .timeZone(tutor.getTimeZone())
                .hourRate(tutor.getHourRate())
                .rating(tutor.getRating())
                .numberOfClasses(tutor.getNumberOfClasses())
                .certificationUrl(tutor.getCertificationUrl())
                .accountStatus(tutor.getAccountStatus().name())
                .createdAt(tutor.getCreatedAt())
                .build();
    }
}
