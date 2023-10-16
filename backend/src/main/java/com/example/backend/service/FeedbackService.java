package com.example.backend.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.backend.entity.Feedback;

public interface FeedbackService {

    Page<Feedback> findAll(Feedback example, Pageable pageable);

    Feedback save(Feedback feedback);

    Optional<Feedback> findById(Long id);
}
