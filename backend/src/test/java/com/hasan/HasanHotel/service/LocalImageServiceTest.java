package com.hasan.HasanHotel.service;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;

class LocalImageServiceTest {

    @Test
    void saveImage_shouldPersistAndReturnPublicUrl() throws Exception {
        LocalImageService localImageService = new LocalImageService();
        MockMultipartFile file = new MockMultipartFile(
                "photo",
                "room.jpg",
                "image/jpeg",
                "test-image".getBytes(StandardCharsets.UTF_8)
        );

        String imageUrl = localImageService.saveImage(file);

        assertThat(imageUrl).startsWith("http://localhost:4040/uploads/");

        Path savedFile = Paths.get("uploads").resolve(imageUrl.substring(imageUrl.lastIndexOf('/') + 1));
        assertThat(Files.exists(savedFile)).isTrue();

        Files.deleteIfExists(savedFile);
    }
}
