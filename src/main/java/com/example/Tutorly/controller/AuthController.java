package com.example.Tutorly.controller;

import org.springframework.http.HttpHeaders;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.dto.request.SignInRequestDTO;
import com.example.Tutorly.dto.request.SignUpRequestDTO;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.dto.response.TutorSignUpRequestDTO;
import com.example.Tutorly.service.interfaces.AuthService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(value = "/tutor/signup", consumes = "multipart/form-data")
    public ResponseEntity<TokensDTO> signUpTutor(
            @RequestPart @Valid TutorSignUpRequestDTO request,
            @RequestPart MultipartFile file) {
        TokensDTO token = authService.tutorSignUp(request, file);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/signin")
    public ResponseEntity<AccessTokenDTO> signIn(@RequestBody SignInRequestDTO request,
            HttpServletResponse servletResponse) {
        TokensDTO tokens = authService.signIn(request);

        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, tokens.getRefreshToken().toString())
                .body(AccessTokenDTO.builder().token(tokens.getAccessToken()).build());
    }

    @PostMapping("/signup")
    public ResponseEntity<AccessTokenDTO> signUp(@RequestBody SignUpRequestDTO request) {
        TokensDTO tokens = authService.studentSignUp(request);
        System.out.println(tokens.getAccessToken());
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, tokens.getRefreshToken().toString())
                .body(AccessTokenDTO.builder().token(tokens.getAccessToken()).build());
    }

    @PostMapping("/refresh")
    public ResponseEntity<AccessTokenDTO> refresh(@CookieValue(value = "refresh_token", required = true) String token) {
        AccessTokenDTO response = authService.refresh(token);
        return ResponseEntity.ok(response);
    }
}
