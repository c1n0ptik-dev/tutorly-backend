package com.example.Tutorly.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInRequestDTO;
import com.example.Tutorly.dto.request.SignUpRequestDTO;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.dto.response.TutorSignUpRequestDTO;
import com.example.Tutorly.service.auth.RefreshTokenService;
import com.example.Tutorly.service.auth.SignInService;
import com.example.Tutorly.service.auth.StudentSignUpService;
import com.example.Tutorly.service.auth.TutorSignUpService;
import com.example.Tutorly.service.interfaces.AuthService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SignInService signInService;
    private final StudentSignUpService signUpService;
    private final TutorSignUpService tutorSignUpService;
    private final RefreshTokenService refreshTokenService;

    public TokensDTO signIn(SignInRequestDTO request) {
        return signInService.signIn(request);
    }

    public TokensDTO studentSignUp(SignUpRequestDTO request) {
        return signUpService.signUp(request);
    }

    public TokensDTO tutorSignUp(TutorSignUpRequestDTO request, MultipartFile file) {
        return tutorSignUpService.signUpTutor(request, file);
    }

    public AccessTokenDTO refresh(String token) {
        return refreshTokenService.refresh(token);
    }

}
