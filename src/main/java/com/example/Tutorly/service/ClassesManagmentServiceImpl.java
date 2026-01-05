package com.example.Tutorly.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfulDTO;
import com.example.Tutorly.dto.request.GenerateClassesRequestDTO;
import com.example.Tutorly.service.classes.ClassesGeneratorService;
import com.example.Tutorly.service.classes.ClassesPerLessonService;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.interfaces.ClassesManagementService;
import com.example.Tutorly.service.mapper.ClassMapper;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassesManagmentServiceImpl implements ClassesManagementService {

    private final ClassesGeneratorService classesGeneratorService;
    private final ClassesPerLessonService classesPerLessonService;
    private final ClassService classService;
    private final ClassMapper classMapper;

    @Override
    public List<ClassDTO> generateClasses(GenerateClassesRequestDTO dto) {
        return classesGeneratorService.generateClasses(dto);
    }

    @Override
    public List<ClassDTO> getClassesByLesson(Long lessonId) {
        return classesPerLessonService.getAvailiableClassesPerLesson(lessonId);
    }

    @Override
    public PaymentSuccessfulDTO getPostPaymentClassInfo(Long classId) {
        return classMapper.toPaymentSuccessfullDTO(classService.getById(classId));
    }
}
