package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.service.interfaces.IAuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping(value = "/tutor/signup", consumes = "multipart/form-data")
    public ResponseEntity<JwtAuthResponse> signUpTutor(
            @RequestPart @Valid TutorSignUpAuthRequest request,
            @RequestPart MultipartFile file) {
        JwtAuthResponse token = authService.signUpTutor(request, file);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/signin")
    public ResponseEntity<JwtAuthResponse> signIn(@RequestBody SignInAuthRequest request) {
        JwtAuthResponse token = authService.signIn(request);
        return ResponseEntity.ok(token);
    }
}
