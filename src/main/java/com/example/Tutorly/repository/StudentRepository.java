package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataStudentRepository;
import com.example.Tutorly.repository.entity.StudentEntity;
import com.example.Tutorly.repository.entityMapper.StudentEntityMapper;
import com.example.Tutorly.repository.interfaces.IStudentRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class StudentRepository implements IStudentRepository {
    private final SpringDataStudentRepository springDataStudentRepository;
    private final StudentEntityMapper studentMapper;

    @Override
    public void save(Student student) {
        StudentEntity studentEnity = studentMapper.toEntity(student);
        springDataStudentRepository.save(studentEnity);
    }

    @Override
    public Student findById(Long id) {
        StudentEntity studentEntity = springDataStudentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));

        return studentMapper.toDomain(studentEntity);
    }

    @Override
    public Student findByEmail(String email) {
        StudentEntity studentEntity = springDataStudentRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
        return studentMapper.toDomain(studentEntity);
    }
}
