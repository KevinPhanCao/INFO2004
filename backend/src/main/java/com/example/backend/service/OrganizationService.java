package com.example.backend.service;

import java.util.Optional;

import com.example.backend.entity.Organization;

public interface OrganizationService {

    Optional<Organization> findById(Long id);
}
