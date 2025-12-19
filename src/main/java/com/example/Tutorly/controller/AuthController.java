package com.example.Tutorly.controller;

import org.springframework.http.HttpHeaders;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.interfaces.IAuthService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping(value = "/tutor/signup", consumes = "multipart/form-data")
    public ResponseEntity<TokensDTO> signUpTutor(
            @RequestPart @Valid TutorSignUpAuthRequest request,
            @RequestPart MultipartFile file) {
        TokensDTO token = authService.tutorSignUp(request, file);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/signin")
    public ResponseEntity<AccessTokenDTO> signIn(@RequestBody SignInAuthRequest request,
            HttpServletResponse servletResponse) {
        TokensDTO tokens = authService.signIn(request);

        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, tokens.getRefreshToken().toString())
                .body(AccessTokenDTO.builder().token(tokens.getAccessToken()).build());
    }

    @PostMapping("/signup")
    public ResponseEntity<AccessTokenDTO> signUp(@RequestBody SignUpAuthRequest request) {
        TokensDTO tokens = authService.studentSignUp(request);
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, tokens.getAccessToken().toString())
                .body(AccessTokenDTO.builder().token(tokens.getAccessToken()).build());
    }

    @PostMapping("/refresh")
    public ResponseEntity<AccessTokenDTO> refresh(@CookieValue(value = "refresh_token", required = true) String token) {
        AccessTokenDTO response = authService.refresh(token);
        return ResponseEntity.ok(response);
    }
}
