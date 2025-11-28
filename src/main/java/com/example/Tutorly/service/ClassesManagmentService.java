package com.example.Tutorly.service;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.request.GenerateClassesDTO;
import com.example.Tutorly.service.classes.BookingService;
import com.example.Tutorly.service.classes.ClassesGeneratorService;
import com.example.Tutorly.service.interfaces.IClassesManagmentService;

import com.example.Tutorly.domain.Class;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassesManagmentService implements IClassesManagmentService {
    private final ClassesGeneratorService classesGeneratorService;
    private final BookingService bookingService;

    @Override
    public List<Class> generateClasses(GenerateClassesDTO dto) {
        return classesGeneratorService.generateClasses(dto);
    }

    @Override
    public Class bookClass(Long id, Principal principal) {
        return bookingService.book(id, principal);
    }
}
