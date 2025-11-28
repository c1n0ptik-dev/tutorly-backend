package com.example.Tutorly.service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.service.auth.SignInService;
import com.example.Tutorly.service.auth.StudentSignUpService;
import com.example.Tutorly.service.auth.TutorSignUpService;
import com.example.Tutorly.service.interfaces.IAuthService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class AuthService implements IAuthService {
    private final SignInService signInService;
    private final StudentSignUpService signUpService;
    private final TutorSignUpService tutorSignUpService;

    public JwtAuthResponse signIn(SignInAuthRequest request) {
        return signInService.signIn(request);
    }

    public JwtAuthResponse studentSignUp(SignUpAuthRequest request) {
        return signUpService.signUp(request);
    }

    public JwtAuthResponse tutorSignUp(TutorSignUpAuthRequest request, MultipartFile file) {
        return tutorSignUpService.signUpTutor(request, file);
    }
}
