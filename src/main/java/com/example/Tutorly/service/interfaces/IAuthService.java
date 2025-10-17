
package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.SignInAuthRequest;
import com.example.Tutorly.dto.tutor.JwtAuthResponse;
import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;

public interface IAuthService {
    JwtAuthResponse signIn(SignInAuthRequest request);

    JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request);
}