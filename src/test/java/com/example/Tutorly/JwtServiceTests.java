package com.example.Tutorly;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.Tutorly.service.JwtService;

@SpringBootTest(properties = {
        "token.secret.key=bXlzdXBlcnNlY3JldGtleW15c3VwZXJzZWNyZXRrZXlteXN1cGVyc2VjcmV0a2V5MTIzNA==",
        "token.expiration=3600000"
})
public class JwtServiceTests {

    @Value("${token.secret.key}")
    private String secretKey;

    @Value("${token.expiration}")
    private long expiration;

    @Autowired
    private JwtService jwtService;

    @Test
    void shouldGenerateAndValidateToken() {
        UserDetails userDetails = new User("username@gmail.com", "", List.of());

        String token = jwtService.generateToken(userDetails);

        assertNotNull(token);
        assertTrue(jwtService.isTokenValid(token, userDetails));
        assertEquals(jwtService.extractUserName(token), userDetails.getUsername());
    }
}
