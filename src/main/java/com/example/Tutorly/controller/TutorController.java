package com.example.Tutorly.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.service.interfaces.ITutorService;

@RestController
@RequestMapping("/tutor")
public class TutorController {
    private final ITutorService tutorService;

    public TutorController(ITutorService tutorService) {
        this.tutorService = tutorService;
    }

    @PostMapping("/registration")
    public List<Tutor> registerTutor(@RequestBody Tutor tutor) {
        return tutorService.register(tutor);
    }
}
