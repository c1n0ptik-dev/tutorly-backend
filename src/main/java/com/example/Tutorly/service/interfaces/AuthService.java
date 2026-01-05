
package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInRequestDTO;
import com.example.Tutorly.dto.request.SignUpRequestDTO;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.dto.response.TutorSignUpRequestDTO;

public interface AuthService {
    TokensDTO signIn(SignInRequestDTO request);

    TokensDTO tutorSignUp(TutorSignUpRequestDTO request, MultipartFile file);

    TokensDTO studentSignUp(SignUpRequestDTO request);

    AccessTokenDTO refresh(String token);
}