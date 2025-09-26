package com.example.Tutorly.dto.tutor;

import com.example.Tutorly.entity.Enums.TeacherStatus;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class TutorResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    private String description;
    private String level;
    private String location;
    private String timeZone;
    private double hourRate;
    private double rating;
    private int numberOfClasses;
    private String certificationUrl;
    private TeacherStatus accountStatus;

    private String photoUrl;
}
