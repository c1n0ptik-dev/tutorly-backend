package com.example.Tutorly.service.auth;

import org.springframework.http.ResponseCookie;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.dto.response.TokensDTO;
import com.example.Tutorly.enums.TutorStatus;
import com.example.Tutorly.service.JwtAccessService;
import com.example.Tutorly.service.JwtRefreshService;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.service.file.TutorFileService;
import com.example.Tutorly.service.mapper.TutorMapper;
import com.example.Tutorly.service.notifications.TutorNotificationService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorSignUpService {
    private final UserService userService;
    private final TutorMapper tutorMapper;
    private final PasswordEncoder passwordEncoder;
    private final TutorService tutorService;
    private final JwtRefreshService jwtRefreshService;
    private final JwtAccessService jwtAccessService;
    private final TutorNotificationService tutorNotificationService;
    private final TutorFileService tutorFileService;

    public TokensDTO signUpTutor(TutorSignUpAuthRequest request, MultipartFile file) {

        userService.verifyUserNotExists(request.getEmail());
        Tutor tutor = tutorMapper.toTutor(request);
        tutor.setAccountStatus(TutorStatus.PENDING);
        tutor.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        tutorFileService.saveTutorFile(tutor, file);

        tutorService.save(tutor);
        ResponseCookie refreshJwt = jwtRefreshService.generateCookie(tutor);
        String accessJwt = jwtAccessService.generateToken(tutor);

        tutorNotificationService.sendSignUpEmail(request);

        return TokensDTO.builder().refreshToken(refreshJwt).accessToken(accessJwt).build();

    }
}
