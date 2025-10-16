package com.example.Tutorly;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.AuthenticationManager;

import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.JwtService;

@SpringBootTest(properties = {
		"token.secret.key=testSecretKeyForJwtThatIsAtLeast256BitsLongForHS256Algorithm",
		"token.expiration=3600000"
})
class TutorlyApplicationTests {

	
    @MockBean
    private IUserRepository userRepository;
    
    @MockBean
    private AuthenticationManager authenticationManager;
    
    @MockBean
    private JwtService jwtService;

	@Test
	void contextLoads() {
	}
}
