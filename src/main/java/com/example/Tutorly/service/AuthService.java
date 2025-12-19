package com.example.Tutorly.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.auth.RefreshTokenService;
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
    private final RefreshTokenService refreshTokenService;

    public TokensDTO signIn(SignInAuthRequest request) {
        return signInService.signIn(request);
    }

    public TokensDTO studentSignUp(SignUpAuthRequest request) {
        return signUpService.signUp(request);
    }

    public TokensDTO tutorSignUp(TutorSignUpAuthRequest request, MultipartFile file) {
        return tutorSignUpService.signUpTutor(request, file);
    }

    public AccessTokenDTO refresh(String token) {
        return refreshTokenService.refresh(token);
    }

}
