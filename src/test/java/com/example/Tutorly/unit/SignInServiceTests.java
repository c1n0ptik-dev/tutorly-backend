package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.ActiveProfiles;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.request.SignInRequestDTO;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.auth.JwtAccessService;
import com.example.Tutorly.service.auth.JwtRefreshService;
import com.example.Tutorly.service.auth.SignInService;
import com.example.Tutorly.service.core.UserService;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class SignInServiceTests {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserService userService;

    @Mock
    private JwtAccessService jwtService;

    @Mock
    private JwtRefreshService jwtRefreshService;

    @InjectMocks
    private SignInService signInService;

    @Test
    void signIn_validRequest_shouldReturnJwtToken() {

        SignInRequestDTO request = new SignInRequestDTO("darii.t@gmail.com", "!@VeryStrongPass1");
        Authentication authMock = mock(Authentication.class);
        User mockUser = new User();

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authMock);
        when(userService.loadUserByUsername("darii.t@gmail.com")).thenReturn(mockUser);
        when(jwtService.generateToken(mockUser)).thenReturn("jwtToken");
        when(jwtRefreshService.generateCookie(mockUser)).thenReturn(ResponseCookie.from("cookie").build());

        TokensDTO auth = signInService.signIn(request);

        assertNotNull(auth);
        assertEquals("jwtToken", auth.getAccessToken());

    }
}
