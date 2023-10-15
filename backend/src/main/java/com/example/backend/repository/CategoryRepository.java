package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Category;

@Transactional(readOnly = true)
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
