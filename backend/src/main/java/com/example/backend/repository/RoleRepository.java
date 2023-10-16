package com.example.backend.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Role;

@Transactional(readOnly = true)
public interface RoleRepository extends CrudRepository<Role, Long> {
}
