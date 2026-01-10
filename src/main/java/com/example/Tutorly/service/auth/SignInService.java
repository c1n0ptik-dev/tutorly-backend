package com.example.Tutorly.service.auth;

import java.util.List;

import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.User;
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

        String role = userService.getRole(request.getEmail());
        User user = userService.loadUserByUsername(request.getEmail());
        user.setAuthorities(List.of(new SimpleGrantedAuthority(role)));
        System.out.println(user);
        ResponseCookie refreshJwt = jwtRefreshService.generateCookie(user);
        String accessJwt = jwtAccessService.generateToken(user);

        return TokensDTO.builder()
                .refreshToken(refreshJwt)
                .accessToken(accessJwt)
                .build();
    }
}
