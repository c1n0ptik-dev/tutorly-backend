package com.example.Tutorly.service.interfaces;

import java.security.Principal;
import java.util.List;

import com.example.Tutorly.dto.request.GenerateClassesDTO;

import com.example.Tutorly.domain.Class;

public interface IClassesManagmentService {

    List<Class> generateClasses(GenerateClassesDTO dto);

    Class bookClass(Long id, Principal principal);

}