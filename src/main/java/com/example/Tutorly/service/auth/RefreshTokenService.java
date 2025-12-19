package com.example.Tutorly.service.auth;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.AccessTokenDTO;
import com.example.Tutorly.exception.InvalidAccessToken;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.service.JwtAccessService;
import com.example.Tutorly.service.JwtRefreshService;
import com.example.Tutorly.service.core.UserDetailsServiceImpl;

import io.micrometer.common.util.StringUtils;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RefreshTokenService {
    private final JwtAccessService jwtAccessService;
    private final JwtRefreshService jwtRefreshService;
    private final UserDetailsServiceImpl userDetailsServiceImpl;

    public AccessTokenDTO refresh(String token) {
        if (token == null) {
            throw new InvalidAccessToken("Token is empty");
        }

        String email = jwtRefreshService.extractUserName(token);

        if (!StringUtils.isNotEmpty(email)) {
            throw new UserNotFoundException("User with this token is not found.");
        }

        UserDetails user = userDetailsServiceImpl.loadUserByUsername(email);

        Boolean valid = jwtRefreshService.isTokenValid(token, user);

        if (valid) {
            String accessToken = jwtAccessService.generateToken(user);
            return AccessTokenDTO.builder().token(accessToken).build();
        } else {
            throw new InvalidAccessToken("Token is not valid anymore.");
        }
    }
}
