package com.example.Tutorly.service.auth;

import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.request.SignInRequestDTO;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.core.UserService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignInService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtRefreshService jwtRefreshService;
    private final JwtAccessService jwtAccessService;

    public TokensDTO signIn(SignInRequestDTO request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userService.loadUserByUsername(request.getEmail());
        ResponseCookie refreshJwt = jwtRefreshService.generateCookie(user);
        String accessJwt = jwtAccessService.generateToken(user);

        return TokensDTO.builder()
                .refreshToken(refreshJwt)
                .accessToken(accessJwt)
                .build();
    }
}
