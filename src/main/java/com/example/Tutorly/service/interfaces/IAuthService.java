
package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;

public interface IAuthService {
    TokensDTO signIn(SignInAuthRequest request);

    TokensDTO tutorSignUp(TutorSignUpAuthRequest request, MultipartFile file);

    TokensDTO studentSignUp(SignUpAuthRequest request);

    AccessTokenDTO refresh(String token);
}