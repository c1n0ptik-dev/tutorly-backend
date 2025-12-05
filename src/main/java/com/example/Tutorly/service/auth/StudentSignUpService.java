package com.example.Tutorly.service.auth;

import org.springframework.http.ResponseCookie;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.service.JwtAccessService;
import com.example.Tutorly.service.JwtRefreshService;
import com.example.Tutorly.service.core.StudentService;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.service.mapper.StudentMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentSignUpService {
    private final UserService userService;
    private final StudentMapper studentMapper;
    private final PasswordEncoder passwordEncoder;
    private final StudentService studentService;
    private final JwtRefreshService jwtRefreshService;
    private final JwtAccessService jwtAccessService;

    public TokensDTO signUp(SignUpAuthRequest request) {
        userService.verifyUserNotExists(request.getEmail());
        Student student = studentMapper.toStudent(request);
        student.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        studentService.save(student);
        ResponseCookie refreshJwt = jwtRefreshService.generateCookie(student);
        String accessJwt = jwtAccessService.generateToken(student);
        return TokensDTO.builder().refreshToken(refreshJwt).accessToken(accessJwt).build();
    }

}
