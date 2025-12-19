package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.LessonEntity;

@Repository
public interface SpringDataLessonRepository extends JpaRepository<LessonEntity, Long> {

}
