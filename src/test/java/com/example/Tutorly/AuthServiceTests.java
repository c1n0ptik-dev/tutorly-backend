package com.example.Tutorly;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.exception.UserAlreadyExsistsException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.Tutorly.mapper.ITutorMapper;
import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.model.User;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.AuthService;
import com.example.Tutorly.service.JwtService;
import com.example.Tutorly.service.interfaces.IEmailService;
import com.example.Tutorly.service.interfaces.IImageStorageService;

import jakarta.mail.MessagingException;

@SpringBootTest
@ActiveProfiles("test")
public class AuthServiceTests {

    @Mock
    private IUserRepository userRepository;

    @Mock
    private ITutorRepository tutorRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private ITutorMapper tutorMapper;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private IImageStorageService imageStorageService;

    @Mock 
    private IEmailService emailService;

    @InjectMocks
    private AuthService authService;

    // ----------------------- TUTOR SIGN UP TESTS -----------------------
    @Test
    void signUpTutorShouldSucceedWhenRequestIsValid() throws MessagingException {

        MultipartFile file = new MockMultipartFile(
                "file",
                "hello.txt",
                "text/plain",
                "Hello world".getBytes());

        TutorSignUpAuthRequest tutorRequest = new TutorSignUpAuthRequest(
                "John Doe",
                "john.doe@example.com",
                "StrongP@ss1",
                "Intermediate");

        Tutor mockTutor = Tutor.builder()
                .fullName(tutorRequest.getFullName())
                .email(tutorRequest.getEmail())
                .level(tutorRequest.getLevel())
                .build();

        when(userRepository.findByEmail(tutorRequest.getEmail())).thenReturn(null);
        when(tutorMapper.toTutor(tutorRequest)).thenReturn(mockTutor);
        when(passwordEncoder.encode(mockTutor.getPassword())).thenReturn("hashedPassword");
        when(imageStorageService.storeImage(file, file.getOriginalFilename(), "certificates")).thenReturn("storage_link");
        doNothing().when(emailService).sendEmail(anyString(), anyString(), anyString());
        when(jwtService.generateToken(mockTutor)).thenReturn("jwtToken");

        JwtAuthResponse response = authService.signUpTutor(tutorRequest, file);

        assertNotNull(response);
        assertEquals("jwtToken", response.getToken());
        verify(tutorRepository).save(mockTutor);
    }

    @Test
    void signUpTutorShouldThrowExceptionWhenEmailExists() {

        MultipartFile file = new MockMultipartFile(
                "file",
                "hello.txt",
                "text/plain",
                "Hello world".getBytes());

        TutorSignUpAuthRequest tutorRequest = new TutorSignUpAuthRequest(
                "Dima Bilan",
                "dima1@example.com",
                "Bilan123!!",
                "C1 - Advanced");

        when(userRepository.findByEmail(tutorRequest.getEmail())).thenReturn(new User());

        assertThrows(UserAlreadyExsistsException.class, () -> authService.signUpTutor(tutorRequest, file));

    }

    // ------------------------- SIGN IN TESTS -------------------------

    @Test
    void signInShouldSuccedWhenRequestIsValid() {

        SignInAuthRequest request = new SignInAuthRequest("darii.t@gmail.com", "!@VeryStrongPass1");
        Authentication authMock = mock(Authentication.class);
        User mockUser = new User();

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authMock);
        when(userRepository.findByEmail("darii.t@gmail.com")).thenReturn(mockUser);
        when(jwtService.generateToken(mockUser)).thenReturn("jwtToken");

        JwtAuthResponse auth = authService.signIn(request);

        assertNotNull(auth);
        assertEquals("jwtToken", auth.getToken());
    
    }

    @Test
    void signInShouldFailWhenUserNotExists() {

        SignInAuthRequest request = new SignInAuthRequest("darii.t@gmail.com", "!@VeryStrongPass1");

        when(userRepository.findByEmail("email")).thenReturn(null);

        assertThrows(UsernameNotFoundException.class, () -> authService.signIn(request));

    }

}
