package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;
import com.example.Tutorly.service.interfaces.ITutorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tutors")
@RequiredArgsConstructor
public class TutorController {
    private final ITutorService tutorService;

    @PostMapping("/registration")
    public ResponseEntity<TutorResponseDTO> registerTutor(@RequestBody @Valid TutorCreationDTO tutor) {
        TutorResponseDTO tutorResponse = tutorService.registerAccount(tutor);
        return ResponseEntity.ok(tutorResponse);
    }
}
