package com.example.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Event;

@Transactional(readOnly = true)
public interface EventRepository extends JpaRepository<Event, Long> {

    Page<Event> findByKeywordContainsOrderByStartTimeDesc(String keyword, Pageable pageable);
}
