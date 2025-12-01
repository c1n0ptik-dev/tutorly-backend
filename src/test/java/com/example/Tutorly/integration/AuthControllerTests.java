package com.example.Tutorly.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataUserRepository;
import com.example.Tutorly.repository.entity.UserEntity;
import com.example.Tutorly.service.AuthService;
import com.example.Tutorly.service.file.TutorFileService;
import com.example.Tutorly.service.notifications.TutorNotificationService;

import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthControllerTests {
        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private TutorFileService tutorFileService;

        @MockBean
        private TutorNotificationService tutorNotificationService;

        @Autowired
        private SpringDataUserRepository springDataUserRepository;

        @Autowired
        private AuthService authService;

        @BeforeEach
        public void settings() {
                springDataUserRepository.deleteAll();
        }

        @Test
        public void signUpTutor_validRequest_shouldReturnJwtToken() throws Exception {
                String plainRequest = """
                                {
                                    "fullName": "John Doe",
                                    "email": "johndoe@gmail.com",
                                    "password": "!11SomeStrongPassword",
                                    "level": "C2"
                                }
                                """;

                MockMultipartFile requestPart = new MockMultipartFile(
                                "request",
                                "request.json",
                                "application/json",
                                plainRequest.getBytes());

                MockMultipartFile filePart = new MockMultipartFile(
                                "file",
                                "resume.pdf",
                                "application/pdf",
                                "fake-file-content".getBytes());

                doNothing().when(tutorFileService).saveTutorFile(mock(Tutor.class), filePart);
                when(tutorNotificationService.sendSignUpEmail(any()))
                                .thenReturn(CompletableFuture.completedFuture(null));

                mockMvc.perform(multipart("/auth/tutor/signup")
                                .file(requestPart)
                                .file(filePart)
                                .accept(MediaType.APPLICATION_JSON))
                                .andDo(print())
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.token").isNotEmpty());
        };

        @SuppressWarnings("null")
        @Test
        public void signUpTutor_invalidRequest_shouldReturnUserAlreadyExistsException() throws Exception {

                UserEntity user = UserEntity.builder()
                                .fullName("John Doe")
                                .email("johndoe@gmail.com")
                                .password("encryptedPassword123")
                                .photoUrl("https://example.com/photo.jpg")
                                .lastLogin(LocalDateTime.now())
                                .createdAt(LocalDateTime.now())
                                .build();

                springDataUserRepository.save(user);

                String plainRequest = """
                                {
                                    "fullName": "John Doe",
                                    "email": "johndoe@gmail.com",
                                    "password": "!11SomeStrongPassword",
                                    "level": "C2"
                                }
                                """;

                MockMultipartFile requestPart = new MockMultipartFile(
                                "request",
                                "request.json",
                                "application/json",
                                plainRequest.getBytes());

                MockMultipartFile filePart = new MockMultipartFile(
                                "file",
                                "resume.pdf",
                                "application/pdf",
                                "fake-file-content".getBytes());

                doNothing().when(tutorFileService).saveTutorFile(mock(Tutor.class), filePart);
                when(tutorNotificationService.sendSignUpEmail(any()))
                                .thenReturn(CompletableFuture.completedFuture(null));

                mockMvc.perform(multipart("/auth/tutor/signup")
                                .file(requestPart)
                                .file(filePart)
                                .accept("application/json"))
                                .andDo(print())
                                .andExpect(status().isConflict())
                                .andExpect(jsonPath("$.additional").value("User with this email already exists."));
        }

        @SuppressWarnings("null")
        @Test
        public void signIn_validRequest_shouldReturnJwtToken() throws Exception {
                String plainRequest = """
                                {
                                    "email": "johndoe@gmail.com",
                                    "password": "encryptedPassword123"
                                }
                                """;

                SignUpAuthRequest user = SignUpAuthRequest.builder().fullName("John Doe").email("johndoe@gmail.com")
                                .password("encryptedPassword123").build();

                authService.studentSignUp(user);

                mockMvc.perform(post("/auth/signin").content(plainRequest).contentType(MediaType.APPLICATION_JSON))
                                .andDo(print())
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.token").isNotEmpty());
        }

        @SuppressWarnings("null")
        @Test
        public void signIn_invalidRequest_shouldThrowBadCredentialsExeption() throws Exception {
                String plainRequest = """
                                {
                                    "email": "johndoe@gmail.com",
                                    "password": "encryptedPassword123"
                                }
                                """;

                mockMvc.perform(post("/auth/signin").content(plainRequest).contentType(MediaType.APPLICATION_JSON))
                                .andDo(print())
                                .andExpect(status().isInternalServerError())
                                .andExpect(jsonPath("$.additional").isNotEmpty());
        }
}
