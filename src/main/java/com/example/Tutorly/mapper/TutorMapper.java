package com.example.Tutorly.mapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;
import com.example.Tutorly.entity.Tutor;

@Component
public class TutorMapper implements ITutorMapper {
    @Override
    public Tutor toTutor(TutorSignUpAuthRequest tutor){
        return Tutor.builder().fullName(tutor.getFullName()).email(tutor.getEmail()).password(tutor.getPassword()).level(tutor.getLevel()).build();
    }
}
