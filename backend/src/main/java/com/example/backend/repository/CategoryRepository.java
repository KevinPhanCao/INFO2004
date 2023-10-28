package com.example.backend.repository;

import com.example.backend.entity.EventCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(readOnly = true)
public interface CategoryRepository extends JpaRepository<EventCategory, Long> {

    @Query(value = "SELECT DISTINCT id FROM event_category", nativeQuery = true)
    List<Long> findAllCategories();

    List<EventCategory> findByName(String name);
}
