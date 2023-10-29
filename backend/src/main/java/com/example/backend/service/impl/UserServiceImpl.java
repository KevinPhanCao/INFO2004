package com.example.backend.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.Optional;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.Event;
import com.example.backend.entity.Participation;
import com.example.backend.repository.EventRepository;
import com.example.backend.repository.ParticipationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.UserService;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ParticipationRepository participationRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> optional = userRepository.findByEmail(username);
        if (optional.isEmpty()) {
            throw new UsernameNotFoundException("No such user");
        }
        return new com.example.backend.security.user.User(optional.get());
    }

    @Override
    public User signup(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
    @Override
    public User uploadAvatar(Long userId, MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }
        if (file.getSize() > 2 * 1024 * 1024) {  // 2 MB
            throw new IllegalArgumentException("File size exceeds 2MB");
        }
        String contentType = file.getContentType();
        if (contentType == null || !(contentType.equals("image/jpeg") || contentType.equals("image/png"))) {
            throw new IllegalArgumentException("Only JPG and PNG images are allowed");
        }

        String avatarUrl = saveFileToStorage(file, userId);

        User user = userRepository.findById(userId).orElseThrow(() -> new Exception("User not found"));
        user.setAvatar(avatarUrl);
        return userRepository.save(user);
    }
    private String saveFileToStorage(MultipartFile file, Long userId) throws IOException {
        // Define the base directory.
        String baseDir = "backend/src/main/resources/public/AvatarUploads";

        // Create the directory if it doesn't exist
        Path dirPath = Paths.get(baseDir);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        // Get the file extension from the original file name
        String fileExtension = getFileExtension(Objects.requireNonNull(file.getOriginalFilename()));

        // Construct file path with userId
        String newFileName = userId + fileExtension;
        Path filePath = dirPath.resolve(newFileName);

        // Save the file to the file system
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Return the path or URL. Here we return the relative path, but with forward slashes.
        return "http://localhost:8080/AvatarUploads/" + newFileName;
    }


    private String getFileExtension(String originalFileName) {
        int dotIndex = originalFileName.lastIndexOf(".");
        if (dotIndex < 0) {
            return ""; // No extension found
        }
        return originalFileName.substring(dotIndex);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }


}
