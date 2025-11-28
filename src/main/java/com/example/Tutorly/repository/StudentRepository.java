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
    private final SpringDataStudentRepository studentRepository;
    private final StudentEntityMapper studentMapper;

    @Override
    @SuppressWarnings("null")
    public void save(Student student){
        StudentEntity studentEnity = studentMapper.toEntity(student);
        studentRepository.save(studentEnity);
    }
}
