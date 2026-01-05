package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseCookie;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.dto.response.TutorSignUpRequestDTO;
import com.example.Tutorly.service.auth.JwtAccessService;
import com.example.Tutorly.service.auth.JwtRefreshService;
import com.example.Tutorly.service.auth.TutorSignUpService;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.service.file.TutorFileService;
import com.example.Tutorly.service.mapper.TutorMapper;
import com.example.Tutorly.service.notifications.TutorNotificationService;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class TutorSignUpTests {

        @Mock
        private UserService userService;

        @Mock
        private TutorMapper tutorMapper;

        @Mock
        private PasswordEncoder passwordEncoder;

        @Mock
        private TutorFileService tutorFileService;

        @Mock
        private TutorService tutorService;

        @Mock
        private JwtAccessService jwtService;

        @Mock
        private JwtRefreshService jwtRefreshService;

        @Mock
        private TutorNotificationService tutorNotificationService;

        @InjectMocks
        private TutorSignUpService tutorSignUpService;

        @Test
        void tutorSignUp_validRequest_shouldReturnJwtToken() throws RuntimeException {

                TutorSignUpRequestDTO request = new TutorSignUpRequestDTO(
                                "John Doe", "john.doe@example.com", "StrongP@ss1", "Intermediate");

                MultipartFile file = new MockMultipartFile(
                                "file", "certificate.pdf", "application/pdf", "PDF content".getBytes());

                Tutor tutor = Tutor.builder()
                                .fullName(request.getFullName())
                                .email(request.getEmail())
                                .level(request.getLevel())
                                .build();

                doNothing().when(userService).verifyUserNotExists(request.getEmail());
                when(tutorMapper.toTutor(request)).thenReturn(tutor);
                when(passwordEncoder.encode(request.getPassword())).thenReturn("hashedPassword");
                doNothing().when(tutorFileService).saveTutorFile(tutor, file);
                doNothing().when(tutorService).save(tutor);

                when(jwtService.generateToken(tutor)).thenReturn("jwtToken");
                
                when(jwtRefreshService.generateCookie(tutor)).thenReturn(ResponseCookie.from("cookie").build());

                TokensDTO response = tutorSignUpService.signUpTutor(request, file);

                assertNotNull(response);
                assertEquals("jwtToken", response.getAccessToken());
        }
}
