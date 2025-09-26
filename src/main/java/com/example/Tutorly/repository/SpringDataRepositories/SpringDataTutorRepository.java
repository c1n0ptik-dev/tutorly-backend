package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorly.entity.Tutor;

public interface SpringDataTutorRepository extends JpaRepository<Tutor, Long> {

}
