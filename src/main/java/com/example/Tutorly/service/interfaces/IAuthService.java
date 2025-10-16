
package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.tutor.JwtAuthResponse;
import com.example.Tutorly.dto.tutor.TutorSignInAuthRequest;
import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;

public interface IAuthService {
    JwtAuthResponse signInTutor(TutorSignInAuthRequest request);
    JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request);
}