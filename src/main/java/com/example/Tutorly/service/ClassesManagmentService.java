package com.example.Tutorly.service;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfullDTO;
import com.example.Tutorly.dto.request.GenerateClassesDTO;
import com.example.Tutorly.service.classes.BookingService;
import com.example.Tutorly.service.classes.ClassesGeneratorService;
import com.example.Tutorly.service.classes.ClassesPerLessonService;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.interfaces.IClassesManagmentService;
import com.example.Tutorly.service.mapper.ClassMapper;
import com.example.Tutorly.domain.Class;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassesManagmentService implements IClassesManagmentService {
    private final ClassesGeneratorService classesGeneratorService;
    private final ClassesPerLessonService classesPerLessonService;
    private final BookingService bookingService;
    private final ClassService classService;
    private final ClassMapper classMapper;

    @Override
    public List<ClassDTO> generateClasses(GenerateClassesDTO dto) {
        return classesGeneratorService.generateClasses(dto);
    }

    @Override
    public List<ClassDTO> getClassesPerLesson(Long lessonId) {
        return classesPerLessonService.getAvailiableClassesPerLesson(lessonId);
    }

    @Override
    public Class book(Long id, Principal principal) {
        return bookingService.book(id, principal);
    }

    @Override
    public PaymentSuccessfullDTO getPostPaymentClassInformation(Long classId){
        return classMapper.toPaymentSuccessfullDTO(classService.getById(classId));
    }
}
