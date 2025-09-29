package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;
import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.service.interfaces.ITutorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tutors")
@RequiredArgsConstructor
public class TutorController {
    private final ITutorService tutorService;


    @GetMapping("{id}")
    public ResponseEntity<Tutor> getTutorById(@PathVariable Long id){
        Tutor tutor = tutorService.getTutorById(id);
        return ResponseEntity.ok(tutor);
    }

    @PostMapping("registration")
    public ResponseEntity<TutorResponseDTO> registerTutor(@RequestBody @Valid TutorCreationDTO tutor) {
        TutorResponseDTO tutorResponse = tutorService.registerAccount(tutor);
        return ResponseEntity.ok(tutorResponse);
    }
}
