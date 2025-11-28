package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.StudentEntity;

@Repository
public interface SpringDataStudentRepository extends JpaRepository<StudentEntity, Long> {

}
