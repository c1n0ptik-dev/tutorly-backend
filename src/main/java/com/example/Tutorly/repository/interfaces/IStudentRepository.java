package com.example.Tutorly.repository.interfaces;

import com.example.Tutorly.domain.Student;

public interface IStudentRepository {

    void save(Student student);

    Student findById(Long id);

    Student findByEmail(String email);
}