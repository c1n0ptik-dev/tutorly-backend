package com.example.Tutorly.controller;

import java.security.Principal;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Tutorly.dto.request.UpdateProfileDTO;
import com.example.Tutorly.dto.response.ProfileDTO;
import com.example.Tutorly.service.interfaces.ProfileService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/profile")
public class ProfileController {
    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<ProfileDTO> getProfileData(Principal principal) {
        String email = principal.getName();
        ProfileDTO profileDTO = profileService.getUserProfileData(email);
        return ResponseEntity.ok(profileDTO);
    }

    @PutMapping("/update")
    public ResponseEntity<Void> updateProfileData(@RequestBody UpdateProfileDTO updateProfileDTO,
            Principal principal) {
        String email = principal.getName();
        profileService.updateProfileData(email, updateProfileDTO);
        return ResponseEntity.ok().build();
    }
}
