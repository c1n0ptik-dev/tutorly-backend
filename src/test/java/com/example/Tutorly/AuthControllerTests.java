package com.example.Tutorly;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Spy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.model.User;
import com.example.Tutorly.repository.TutorRepository;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.AuthService;
import com.example.Tutorly.service.interfaces.IAuthService;
import com.example.Tutorly.service.interfaces.IEmailService;
import com.example.Tutorly.service.interfaces.IImageStorageService;

import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Optional;


// Integration tests does not work
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IImageStorageService imageStorage;

    @MockBean
    private IEmailService emailService;

    @MockBean
    private IUserRepository userRepository;


    @Test
    public void signUpTutor_shouldReturnTokenSuccessfullScenario() throws Exception {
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

        when(imageStorage.storeImage(filePart, "string", "string")).thenReturn("path");
        doNothing().when(emailService).sendEmail(plainRequest, plainRequest, plainRequest);


        mockMvc.perform(multipart("/auth/tutor/signup")
                .file(requestPart)
                .file(filePart)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
    };

    @Test
    public void signUpTutor_shouldReturnErrorIfUserAlreadyExists() throws Exception {
        // Compare to previously added user.

        when(userRepository.findByEmail("johndoe@gmail.com")).thenReturn(new User());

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

        when(imageStorage.storeImage(filePart, "string", "string")).thenReturn("path");
        doNothing().when(emailService).sendEmail(plainRequest, plainRequest, plainRequest);

        mockMvc.perform(multipart("/auth/tutor/signup")
                .file(requestPart)
                .file(filePart)
                .accept("application/json"))
                .andDo(print())
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.additional").value("User with this email already exists."));
    }

}
