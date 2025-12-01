package com.example.Tutorly.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.service.interfaces.IFileValidatorService;

@Service
public class FileValidatorService implements IFileValidatorService {

    @Override
    public boolean isValid(MultipartFile file){
        return file.getSize() < 5 * 1024 * 1024 && "application/pdf".equals(file.getContentType());
    }
}
