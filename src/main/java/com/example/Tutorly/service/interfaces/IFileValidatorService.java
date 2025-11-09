package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

public interface IFileValidatorService {

    boolean isValid(MultipartFile file);

}