package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    String storeFile(MultipartFile file, String fileName, String fileType);

}