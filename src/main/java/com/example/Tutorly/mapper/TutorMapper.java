package com.example.Tutorly.mapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.model.Tutor;

@Component
public class TutorMapper implements ITutorMapper {
    @Override
    public Tutor toTutor(TutorSignUpAuthRequest tutor){
        return Tutor.builder().fullName(tutor.getFullName()).email(tutor.getEmail()).password(tutor.getPassword()).level(tutor.getLevel()).build();
    }
}
