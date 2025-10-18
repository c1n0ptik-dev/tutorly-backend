package com.example.Tutorly;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;

import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.JwtService;

@SpringBootTest
class TutorlyApplicationTests {

	
    @Mock
    private IUserRepository userRepository;
    
    @Mock
    private AuthenticationManager authenticationManager;
    
    @Mock
    private JwtService jwtService;

	@Test
	void contextLoads() {
	}
}
