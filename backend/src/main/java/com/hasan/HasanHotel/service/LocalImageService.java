package com.hasan.HasanHotel.service;

import com.hasan.HasanHotel.exception.OurException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class LocalImageService {

    private final Path uploadDir = Paths.get("uploads");
    private static final String IMAGE_BASE_URL = "http://localhost:4040/uploads/";

    public LocalImageService() {
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }

    public String saveImage(MultipartFile photo) {

        try {
            if (photo == null || photo.isEmpty()) {
                throw new OurException("Image file is empty");
            }

            String originalFilename = photo.getOriginalFilename();

            String extension = "";

            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(
                        originalFilename.lastIndexOf(".")
                );
            }

            String filename = UUID.randomUUID() + extension;

            Path filePath = uploadDir.resolve(filename);

            Files.copy(
                    photo.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return IMAGE_BASE_URL + filename;

        } catch (Exception e) {
            throw new OurException(
                    "Unable to save image locally: " + e.getMessage()
            );
        }
    }
}