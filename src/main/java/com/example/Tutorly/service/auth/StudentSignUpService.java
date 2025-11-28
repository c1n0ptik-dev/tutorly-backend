package com.example.Tutorly.service.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.request.SignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.service.JwtService;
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
    private final JwtService jwtService;

    public JwtAuthResponse signUp(SignUpAuthRequest request) {
        userService.verifyUserNotExists(request.getEmail());
        Student student = studentMapper.toStudent(request);
        student.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        studentService.save(student);
        String jwtToken = jwtService.generateToken(student);
        return JwtAuthResponse.builder().token(jwtToken).build();
    }

}
