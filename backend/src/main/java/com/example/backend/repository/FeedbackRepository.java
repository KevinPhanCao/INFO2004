package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Feedback;

@Transactional(readOnly = true)
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
