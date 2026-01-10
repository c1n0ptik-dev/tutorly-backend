package com.example.Tutorly.service.core;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.repository.interfaces.IStudentRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentService {
        private final IStudentRepository studentRepository;

        public void save(Student student) {
                studentRepository.save(student);
        }

        public Student findById(Long id) {
                return studentRepository.findById(id);
        }

        public Student findByEmail(String email) {
                return studentRepository.findByEmail(email);
        }

}
