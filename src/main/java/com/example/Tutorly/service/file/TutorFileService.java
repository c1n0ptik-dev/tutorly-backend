package com.example.Tutorly.service.file;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.exception.ImageStorageException;
import com.example.Tutorly.exception.InvalidFileException;
import com.example.Tutorly.service.interfaces.IFileStorageService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class TutorFileService {

    private final IFileStorageService fileStorageService;
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;
    private static final String FILE_FORMAT = "application/pdf";

    public void saveTutorFile(Tutor tutor, MultipartFile file) {
        if (file == null)
            return;

        if (!isValid(file)) {
            throw new InvalidFileException("Uploaded file is not valid.");
        }

        try {
            String fileUrl = fileStorageService.storeFile(file, file.getOriginalFilename(), "certificates");
            tutor.setCertificationUrl(fileUrl);
        } catch (RuntimeException ex) {
            log.error("Failed to store certification file", ex);
            throw new ImageStorageException("Failed to store the certification file.");
        }
    }

    public boolean isValid(MultipartFile file) {
        return file.getSize() < MAX_FILE_SIZE && FILE_FORMAT.equals(file.getContentType());
    }
}
