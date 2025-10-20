package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.SignInAuthRequest;
import com.example.Tutorly.dto.tutor.JwtAuthResponse;
import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;
import com.example.Tutorly.service.interfaces.IAuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping(value="/tutor/signup", consumes="multipart/form-data")
    public ResponseEntity<JwtAuthResponse> signUpTutor(
        @RequestPart @Valid TutorSignUpAuthRequest request, 
        @RequestPart MultipartFile file) {
        JwtAuthResponse token = authService.signUpTutor(request, file);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/tutor/signin")
    public ResponseEntity<JwtAuthResponse> signInTutor(@RequestBody SignInAuthRequest tutor) {
        JwtAuthResponse token = authService.signIn(tutor);
        return ResponseEntity.ok(token);
    }
}
