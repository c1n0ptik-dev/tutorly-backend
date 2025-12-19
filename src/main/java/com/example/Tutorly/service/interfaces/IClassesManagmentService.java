package com.example.Tutorly.service.interfaces;

import java.security.Principal;
import java.util.List;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfullDTO;
import com.example.Tutorly.dto.request.GenerateClassesDTO;

public interface IClassesManagmentService {

    List<ClassDTO> generateClasses(GenerateClassesDTO dto);

    List<ClassDTO> getClassesPerLesson(Long lessonId);

    PaymentSuccessfullDTO getPostPaymentClassInformation(Long classId);

    Class book(Long id, Principal principal);

}