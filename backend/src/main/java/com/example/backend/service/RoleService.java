package com.example.backend.service;

import java.util.Optional;

import com.example.backend.entity.Role;

public interface RoleService {

    Optional<Role> findById(Long id);
}
