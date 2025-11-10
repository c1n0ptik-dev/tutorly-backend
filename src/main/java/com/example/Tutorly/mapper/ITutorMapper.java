package com.example.Tutorly.mapper;

import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.model.Tutor;

public interface ITutorMapper {

    Tutor toTutor(TutorSignUpAuthRequest tutor);

}