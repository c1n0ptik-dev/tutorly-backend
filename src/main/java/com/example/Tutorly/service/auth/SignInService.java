package com.example.Tutorly.service.auth;

import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.JwtAccessService;
import com.example.Tutorly.service.JwtRefreshService;
import com.example.Tutorly.service.core.UserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SignInService {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtRefreshService jwtRefreshService;
    private final JwtAccessService jwtAccessService;

    public TokensDTO signIn(SignInAuthRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userService.loadUserByUsername(request.getEmail());
        ResponseCookie refreshJwt = jwtRefreshService.generateCookie(user);
        String accessJwt = jwtAccessService.generateToken(user);

        return TokensDTO.builder().refreshToken(refreshJwt).accessToken(accessJwt).build();
    }
}
