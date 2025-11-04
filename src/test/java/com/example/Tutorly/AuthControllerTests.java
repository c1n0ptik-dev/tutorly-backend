package com.example.Tutorly;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.Tutorly.repository.TutorRepository;
import com.example.Tutorly.service.interfaces.IImageStorageService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private TutorRepository tutorRepository;

    @MockBean
    private IImageStorageService imageStorage;

    @Test
    public void signUpTutor_shouldReturnTokenSuccessfullScenario() throws Exception{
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
        
        when(imageStorage.storeImage(filePart, "something", "something")).thenReturn("save_link");

        mockMvc.perform(multipart("/auth/tutor/signup")
                .file(requestPart)
                .file(filePart)
                .accept("application/json"))
                .andDo(print()) 
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
    };

}

