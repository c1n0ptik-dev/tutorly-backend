package com.example.Tutorly.service.interfaces;

import java.util.List;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfulDTO;
import com.example.Tutorly.dto.request.GenerateClassesRequestDTO;

public interface ClassesManagementService {

    List<ClassDTO> generateClasses(GenerateClassesRequestDTO dto);

    List<ClassDTO> getClassesByLesson(Long lessonId);

    PaymentSuccessfulDTO getPostPaymentClassInfo(Long classId);

}