package com.example.Tutorly.repository.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import com.example.Tutorly.enums.TutorStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Getter
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("TUTOR")
public class TutorEntity extends UserEntity {

    @Column(name = "description")
    private String description;

    @Column(name = "level")
    private String level;

    @Column(name = "location")
    private String location;

    @Column(name = "time_zone")
    private String timeZone;

    @Column(name = "class_length")
    private Integer classLength;

    @Column(name = "hour_rate")
    private Double hourRate;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "review_count")
    private Integer reviewCount;

    @Column(name = "student_count")
    private Integer studentCount;

    @Column(name = "number_of_classes")
    private Integer numberOfClasses;

    @Column(name = "certification_url")
    private String certificationUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "tutor_status")
    private TutorStatus accountStatus;

    @OneToMany(mappedBy = "tutor", fetch = FetchType.LAZY)
    private List<SpecializationEntity> specializations;

    @OneToMany(mappedBy = "tutor", fetch = FetchType.LAZY)
    private List<LanguageEntity> languages;

    @OneToMany(mappedBy = "tutor", fetch = FetchType.LAZY)
    private List<LessonEntity> lessons;

    public TutorEntity(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, LocalDateTime createdAt, String description, String level, String location,
            String timeZone, Integer classLength, double hourRate, Double rating, Integer reviewCount,
            Integer studentCount, Integer numberOfClasses, String certificationUrl, TutorStatus accountStatus) {
        super(id, fullName, email, password, photoUrl, lastLogin, createdAt);
        this.description = description;
        this.level = level;
        this.location = location;
        this.timeZone = timeZone;
        this.classLength = classLength;
        this.hourRate = hourRate;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.studentCount = studentCount;
        this.numberOfClasses = numberOfClasses;
        this.certificationUrl = certificationUrl;
        this.accountStatus = accountStatus;
    }

}
