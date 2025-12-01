package com.example.Tutorly.service.interfaces;

import org.springframework.web.multipart.MultipartFile;

public interface IImageStorageService {

    String storeImage(MultipartFile file, String fileName, String fileType);

}