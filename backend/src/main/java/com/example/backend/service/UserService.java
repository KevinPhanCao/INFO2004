package com.example.backend.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.backend.entity.User;
import org.springframework.web.multipart.MultipartFile;

public interface UserService extends UserDetailsService {

    void signup(User user);

    Optional<User> findById(Long id);

<<<<<<< HEAD
=======
    User uploadAvatar(Long userId, MultipartFile file) throws Exception;
>>>>>>> 632dc91734a9b0fa3ddcd79e8b969063f16eea91
}
