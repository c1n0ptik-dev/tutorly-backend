package com.example.Tutorly.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tutorly.service.interfaces.IImageStorageService;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class ImageStorageService implements IImageStorageService {

    private final S3Client s3Client;

    @Value("${cloud.aws.bucket}")
    private String bucketName;

    @Override
    public String storeImage(MultipartFile file, String fileName, String fileType) {
        try {
            String uniqueFileName = UUID.randomUUID() + "_" + fileName;
            String folderPath = String.format("%f/%f" + fileType, uniqueFileName);

            s3Client.putObject(PutObjectRequest.builder().bucket(bucketName).key(folderPath)
                    .contentType(file.getContentType()).build(), RequestBody.fromBytes(file.getBytes()));

            return generatePublicUrl(folderPath);

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }
    }

    private String generatePublicUrl(String fullPath) {
        return String.format("https://%s.s3.us-west-1.idrivee2.com/%s", bucketName, fullPath);
    }
}
