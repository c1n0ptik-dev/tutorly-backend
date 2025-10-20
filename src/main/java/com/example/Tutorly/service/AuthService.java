package com.example.Tutorly.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.SignInAuthRequest;
import com.example.Tutorly.dto.tutor.JwtAuthResponse;
import com.example.Tutorly.dto.tutor.TutorSignUpAuthRequest;
import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.mapper.ITutorMapper;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.interfaces.IAuthService;
import com.example.Tutorly.service.interfaces.IImageStorageService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService implements IAuthService {
    private final IUserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final ITutorMapper tutorMapper;
    private final ITutorRepository tutorRepository;
    private final IImageStorageService imageStorageService;

    public JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request, MultipartFile file) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User with " + request.getEmail() + " already exists");
        }
        Tutor tutor = tutorMapper.toTutor(request);
        tutor.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        tutor.setCertificationUrl(imageStorageService.storeImage(file,
                file.getOriginalFilename(), "certificates"));
        tutorRepository.save(tutor);
        String jwt = jwtService.generateToken(tutor);

        return JwtAuthResponse.builder().token(jwt).build();

    }

    public JwtAuthResponse signIn(SignInAuthRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException(null));

        var jwt = jwtService.generateToken(user);

        return JwtAuthResponse.builder().token(jwt).build();
    }

}
