package com.example.Tutorly.mapper;

import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;
import com.example.Tutorly.entity.Tutor;

public interface ITutorMapper {

    Tutor toTutor(TutorSignUpAuthRequest tutor);

}