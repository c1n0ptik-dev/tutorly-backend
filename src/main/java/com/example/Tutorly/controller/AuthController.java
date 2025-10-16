package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Tutorly.dto.tutor.JwtAuthResponse;
import com.example.Tutorly.dto.tutor.TutorSignInAuthRequest;
import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;
import com.example.Tutorly.service.interfaces.IAuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping("/tutor/signup")
    public ResponseEntity<JwtAuthResponse> signUpTutor(@RequestBody @Valid TutorSignUpAuthRequest request){
        JwtAuthResponse token = authService.signUpTutor(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/tutor/signin")
    public ResponseEntity<JwtAuthResponse> signInTutor(@RequestBody TutorSignInAuthRequest tutor) {
        JwtAuthResponse token = authService.signInTutor(tutor);
        return ResponseEntity.ok(token);
    }
}
