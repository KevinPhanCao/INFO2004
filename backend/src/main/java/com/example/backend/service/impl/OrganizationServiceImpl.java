package com.example.backend.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.constant.OrganizationStatus;
import com.example.backend.entity.Organization;
import com.example.backend.entity.User;
import com.example.backend.repository.OrganizationRepository;
import com.example.backend.repository.RoleRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.OrganizationService;

@Service
public class OrganizationServiceImpl implements OrganizationService {
    @Autowired
    private OrganizationRepository organizationRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Transactional
    @Override
    public void signup(Organization organization, User user) {
        organization.setStatus(OrganizationStatus.NOT_AUTHENTICATED);
        organization = organizationRepository.save(organization);
        user.setOrganization(organization);
        roleRepository.findByName("organization").ifPresent(user::setRole);
        userRepository.save(user);
    }

    @Override
    public Organization save(Organization organization) {
        return organizationRepository.save(organization);
    }

    @Override
    public Optional<Organization> findById(Long id) {
        return organizationRepository.findById(id);
    }

    @Override
    public Page<Organization> findAll(Pageable pageable) {
        return organizationRepository.findAll(pageable);
    }
}
