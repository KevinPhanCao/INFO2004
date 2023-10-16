package com.example.backend.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.backend.entity.Organization;
import com.example.backend.entity.User;

public interface OrganizationService {

    Organization save(Organization organization);

    Optional<Organization> findById(Long id);

    Page<Organization> findAll(Pageable pageable);

    void submitVerification(Organization organization, User user);
}
