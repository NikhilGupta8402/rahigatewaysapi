package com.rahigatewaysapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.io.InputStream;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path root = Paths.get("uploads").toAbsolutePath();

    public FileStorageService() throws Exception {
        Files.createDirectories(root);
    }

    public String saveFile(MultipartFile file) {
        try {
            String ext = "";
            String original = file.getOriginalFilename();
            if (original != null && original.contains(".")) {
                ext = original.substring(original.lastIndexOf("."));
            }

            String filename = UUID.randomUUID() + ext;
            Path target = root.resolve(filename);

            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }

            return "/uploads/" + filename;
        } catch (Exception e) {
            throw new RuntimeException("Cannot save file", e);
        }
    }
}
