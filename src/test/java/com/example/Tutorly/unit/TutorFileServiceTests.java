package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.exception.InvalidFileException;
import com.example.Tutorly.service.file.FileStorageServiceImpl;
import com.example.Tutorly.service.file.TutorFileService;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class TutorFileServiceTests {
    @Mock
    private FileStorageServiceImpl fileStorageService;

    @InjectMocks
    private TutorFileService tutorFileService;

    @Test
    public void saveTutorFile_validRequest_doNothing() {
        Tutor tutor = new Tutor();
        MultipartFile file = mock(MultipartFile.class);

        when(file.getSize()).thenReturn(1024L);
        when(file.getContentType()).thenReturn("application/pdf");
        when(file.getOriginalFilename()).thenReturn("certificate.pdf");

        when(fileStorageService.storeFile(file, "certificate.pdf", "certificates")).thenReturn("fileUrl");

        assertDoesNotThrow(() -> tutorFileService.saveTutorFile(tutor, file));
        assertEquals("fileUrl", tutor.getCertificationUrl());
    }

    @Test
    public void saveTutorFile_invalidRequest_largeFileSize_ThrowInvalidFileException() {
        MultipartFile file = mock(MultipartFile.class);

        Tutor tutor = new Tutor();
        doReturn(10_000_000L).when(file).getSize();

        assertThrows(
                InvalidFileException.class,
                () -> tutorFileService.saveTutorFile(tutor, file));
    }

    @Test
    public void saveTutorFile_invalidRequest_inapropriateFormat_ThrowInvalidFileException() {
        MultipartFile file = mock(MultipartFile.class);

        Tutor tutor = new Tutor();
        doReturn("application/json").when(file).getContentType();

        assertThrows(
                InvalidFileException.class,
                () -> tutorFileService.saveTutorFile(tutor, file));
    }
}
