package com.tjtest.backend.infrastructure.storage;

import com.tjtest.backend.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class LocalStorageService {

    private static final String UPLOAD_DIR = "uploads";
    private static final long MAX_SIZE = 10 * 1024 * 1024;

    public String store(MultipartFile file) {
        validateFile(file);

        String extension = getExtension(file.getOriginalFilename());
        String fileKey = UUID.randomUUID() + "." + extension;

        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            Files.copy(file.getInputStream(), uploadPath.resolve(fileKey));
            return fileKey;
        } catch (IOException e) {
            throw new BusinessException("Failed to store file");
        }
    }

    public byte[] load(String fileKey) {
        try {
            return Files.readAllBytes(Paths.get(UPLOAD_DIR).resolve(fileKey));
        } catch (IOException e) {
            throw new BusinessException("File not found");
        }
    }

    private void validateFile(MultipartFile file) {
        if (file.getSize() > MAX_SIZE) throw new BusinessException("File exceeds 10MB limit");
        String extension = getExtension(file.getOriginalFilename()).toLowerCase();
        if (extension.equals("exe")) throw new BusinessException("File type .exe is not allowed");
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return "bin";
        return filename.substring(filename.lastIndexOf('.') + 1);
    }
}
