package com.example.backend.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.backend.entity.User;
import org.springframework.web.multipart.MultipartFile;

public interface UserService extends UserDetailsService {

    void signup(User user);

    Optional<User> findById(Long id);


    User uploadAvatar(Long userId, MultipartFile file) throws Exception;

    Optional<User> findByEmail(String email);

    User save(User user);

}
