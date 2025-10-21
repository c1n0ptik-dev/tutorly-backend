package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorly.repository.entity.TutorEntity;

public interface SpringDataTutorRepository extends JpaRepository<TutorEntity, Long>{

}
