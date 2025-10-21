
package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;

public interface IAuthService {
    JwtAuthResponse signIn(SignInAuthRequest request);

    JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request, MultipartFile file);
}