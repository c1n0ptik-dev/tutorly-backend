package com.example.Tutorly.service.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.service.JwtService;
import com.example.Tutorly.service.core.UserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SignInService {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;

    public JwtAuthResponse signIn(SignInAuthRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userService.loadUserByUsername(request.getEmail());
        var jwt = jwtService.generateToken(user);

        return JwtAuthResponse.builder().token(jwt).build();
    }

}
