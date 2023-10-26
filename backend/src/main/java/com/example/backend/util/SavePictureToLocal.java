package com.example.backend.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

public class SavePictureToLocal {

    public static String saveFileToStorage(MultipartFile file, String originalFileName) throws IOException {
        // Define the base directory.
        String baseDir = "uploads";

        // Create the directory if it doesn't exist
        Path dirPath = Paths.get(baseDir);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        // Get the file extension from the original file name
        String fileExtension = getFileExtension(Objects.requireNonNull(file.getOriginalFilename()));

        // Construct file path with userId
        String newFileName = originalFileName + fileExtension;
        Path filePath = dirPath.resolve(newFileName);

        // Check for file name collision and adjust the file name if necessary
        int counter = 1;
        while (Files.exists(filePath)) {
            newFileName = originalFileName + "_" + counter + fileExtension;
            filePath = dirPath.resolve(newFileName);
            counter++;
        }

        // Save the file to the file system
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Return the path or URL. Here we return the relative path.
        return filePath.toString();
    }

    public static String getFileExtension(String originalFileName) {
        int dotIndex = originalFileName.lastIndexOf(".");
        if (dotIndex < 0) {
            return ""; // No extension found
        }
        return originalFileName.substring(dotIndex);
    }
}
