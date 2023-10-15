package com.example.backend.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Organization;

@Transactional(readOnly = true)
public interface OrganizationRepository extends CrudRepository<Organization, Long> {
}
