package com.companydirectory.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {
    private final Path rootDir;

    public FileStorageService(@Value("${app.file.upload-dir:uploads}") String uploadDir) throws IOException {
        this.rootDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(rootDir.resolve("photos"));
        Files.createDirectories(rootDir.resolve("attachments"));
    }

    public String storeFile(MultipartFile file, String subDir) throws IOException {
        String original = file.getOriginalFilename();
        String ext = "";
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf("."));
        }
        String filename = UUID.randomUUID().toString() + ext;
        Path target = rootDir.resolve(subDir).resolve(filename);
        Files.copy(file.getInputStream(), target);
        return filename;
    }

    public Path load(String subDir, String filename) {
        return rootDir.resolve(subDir).resolve(filename);
    }
}
