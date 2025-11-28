
package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;

public interface IAuthService {
    public JwtAuthResponse signIn(SignInAuthRequest request);

    JwtAuthResponse tutorSignUp(TutorSignUpAuthRequest request, MultipartFile file);

    JwtAuthResponse studentSignUp(SignUpAuthRequest request);
}