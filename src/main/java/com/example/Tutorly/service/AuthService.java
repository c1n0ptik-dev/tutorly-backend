package com.example.Tutorly.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.exception.EmailSendingException;
import com.example.Tutorly.exception.UserAlreadyExsistsException;
import com.example.Tutorly.mapper.ITutorMapper;
import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.interfaces.IAuthService;
import com.example.Tutorly.service.interfaces.IEmailService;
import com.example.Tutorly.service.interfaces.IImageStorageService;

import jakarta.mail.MessagingException;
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
    private final IEmailService emailService;

    public JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request, MultipartFile file) {
        UserDetails user = userRepository.findByEmail(request.getEmail());

        if (user != null) {
            throw new UserAlreadyExsistsException(user.getUsername());
        }

        Tutor tutor = tutorMapper.toTutor(request);
        
        tutor.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        tutor.setCertificationUrl(imageStorageService.storeImage(file,
                file.getOriginalFilename(), "certificates"));

        tutorRepository.save(tutor);
        String jwt = jwtService.generateToken(tutor);

        try {
            emailService.sendEmail(request.getEmail(), "Welcome! Your Tutor Account Is Pending Verification", "pending-verification-email");
        } catch (MessagingException ex){
            throw new EmailSendingException(tutor.getEmail());
        }

        return JwtAuthResponse.builder().token(jwt).build();

    }

    public JwtAuthResponse signIn(SignInAuthRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userRepository.findByEmail(request.getEmail());

        if (user == null){
            throw new UsernameNotFoundException("User not found.");
        }

        var jwt = jwtService.generateToken(user);

        return JwtAuthResponse.builder().token(jwt).build();
    }

}
