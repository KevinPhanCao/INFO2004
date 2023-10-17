package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Organization;

@Transactional(readOnly = true)
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
}
