package com.example.Tutorly;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.test.context.TestPropertySource;

import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.JwtService;
import com.example.Tutorly.service.interfaces.IImageStorageService;

@SpringBootTest
@TestPropertySource(properties = {
        // AWS / Cloud Storage
        "cloud.aws.bucket=test-bucket",
        "cloud.aws.credentials.access-key=TEST",
        "cloud.aws.credentials.secret-access-key=TEST",
        "cloud.aws.endpoint=http://localhost:9000",

        // JWT
        "token.secret.key=TEST_SECRET_KEY",
        "token.expiration=360000"
})
class TutorlyApplicationTests {

	
    @Mock
    private IUserRepository userRepository;
    
    @Mock
    private AuthenticationManager authenticationManager;
    
    @Mock
    private JwtService jwtService;

    @Mock 
    private IImageStorageService storageService;

	@Test
	void contextLoads() {
	}
}
