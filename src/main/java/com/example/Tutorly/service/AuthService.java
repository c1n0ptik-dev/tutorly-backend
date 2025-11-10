package com.example.Tutorly.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.dto.request.SignInAuthRequest;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.JwtAuthResponse;
import com.example.Tutorly.exception.EmailSendingException;
import com.example.Tutorly.exception.ImageStorageException;
import com.example.Tutorly.exception.InvalidFileException;
import com.example.Tutorly.exception.UserAlreadyExistsException;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.interfaces.IAuthService;
import com.example.Tutorly.service.interfaces.IEmailService;
import com.example.Tutorly.service.interfaces.IFileValidatorService;
import com.example.Tutorly.service.interfaces.IImageStorageService;
import com.example.Tutorly.service.mapper.TutorMapper;

import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.example.Tutorly.enums.TutorStatus;

@Slf4j
@Service
@AllArgsConstructor
public class AuthService implements IAuthService {

    private final IUserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final TutorMapper tutorMapper;
    private final ITutorRepository tutorRepository;
    private final IImageStorageService imageStorageService;
    private final IEmailService emailService;
    private final IFileValidatorService fileValidatorService;

    public JwtAuthResponse signUpTutor(TutorSignUpAuthRequest request, MultipartFile file) {

        checkUserExists(request.getEmail());
        Tutor tutor = tutorMapper.toTutor(request);
        tutor.setAccountStatus(TutorStatus.PENDING);
        tutor.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        saveTutorFile(tutor, file);

        tutorRepository.save(tutor);
        String jwt = jwtService.generateToken(tutor);

        sendTutorSignUpEmail(request);

        return JwtAuthResponse.builder().token(jwt).build();

    }

    public JwtAuthResponse signIn(SignInAuthRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails user = userRepository.findByEmail(request.getEmail());

        if (user == null) {

            log.error("User not found error.");
            throw new UserNotFoundException("User not found: " + request.getEmail());
        }

        var jwt = jwtService.generateToken(user);

        return JwtAuthResponse.builder().token(jwt).build();
    }

    public void checkUserExists(String email) {
        UserDetails user = userRepository.findByEmail(email);

        if (user != null) {

            log.error("User already exists.");
            throw new UserAlreadyExistsException(user.getUsername());
        }
    }

    public void saveTutorFile(Tutor tutor, MultipartFile file) {
        if (file == null)
            return;

        if (!fileValidatorService.isValid(file)) {
            throw new InvalidFileException("Uploaded file is not valid.");
        }

        try {
            String fileUrl = imageStorageService.storeImage(file, file.getOriginalFilename(), "certificates");
            tutor.setCertificationUrl(fileUrl);
        } catch (RuntimeException ex) {
            log.error("Failed to store certification file", ex);
            throw new ImageStorageException("Failed to store the certification file.");
        }
    }

    @Async
    public CompletableFuture<Void> sendTutorSignUpEmail(TutorSignUpAuthRequest request) {
        try {
            emailService.sendEmail(request.getEmail(),
                    "Welcome! Your Tutor Account Is Pending Verification",
                    "pending-verification-email");
            return CompletableFuture.completedFuture(null);
        } catch (MessagingException ex) {

            log.error("Error sending email to {}", request.getEmail(), ex);
            return CompletableFuture.failedFuture(new EmailSendingException(request.getEmail()));
        }
    }

}
