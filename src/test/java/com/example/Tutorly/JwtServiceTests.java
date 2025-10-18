package com.example.Tutorly;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.Tutorly.entity.Admin;
import com.example.Tutorly.entity.Student;
import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.entity.Enums.AdminLevel;
import com.example.Tutorly.entity.Enums.StudentStatus;
import com.example.Tutorly.entity.Enums.TeacherStatus;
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

    @Test
    void shouldSetProperUserAuthorities() {
        Admin admin = new Admin(
                1L,
                "Alice Johnson",
                "admin@tutorly.com",
                "$2a$10$7sM8P8m4UeK2DfxNnFpI3u2fTDC3qPFDqrb2mD9ywbV2A8qBvW5se",
                "https://example.com/photos/admin1.jpg",
                LocalDateTime.now().minusDays(1),
                AdminLevel.SUPERADMIN);

        Student student = new Student(
                2L,
                "John Doe",
                "student@tutorly.com",
                "$2a$10$8hS7QnM0tSgS.BV/yBQ0xOjJz.f2OEEyPjF8O6I0WjMJkE7zD2w6m",
                "https://example.com/photos/student1.jpg",
                LocalDateTime.now().minusHours(5),
                "A dedicated learner focusing on programming languages.",
                "Berlin, Germany",
                "Europe/Berlin",
                StudentStatus.ACTIVE);

        Tutor tutor = new Tutor(
                3L,
                "Emily Carter",
                "tutor@tutorly.com",
                "$2a$10$XfSaA9J1w0p1ZKkCPqG9/eTuD3Q0G7jHlI7rYQ6GgGQb0Cq0Jr.4G",
                "https://example.com/photos/tutor1.jpg",
                LocalDateTime.now().minusDays(2),
                "Experienced English tutor specializing in IELTS preparation.",
                "C2",
                "London, UK",
                "Europe/London",
                25.00,
                4.8,
                120,
                "https://example.com/certificates/ielts-cert.pdf",
                TeacherStatus.VERIFIED);

        Collection<? extends GrantedAuthority> studentAuthorities = student.getAuthorities();
        Collection<? extends GrantedAuthority> tutorAuthorities = tutor.getAuthorities();
        Collection<? extends GrantedAuthority> adminAuthorities = admin.getAuthorities();

        String studentRole = studentAuthorities.stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("NO_ROLE");

        String tutorRole = tutorAuthorities.stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("NO_ROLE");

        String adminRole = adminAuthorities.stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("NO_ROLE");

        assertEquals("STUDENT", studentRole);
        assertEquals("TUTOR", tutorRole);
        assertEquals("SUPERADMIN", adminRole);
    }
}
