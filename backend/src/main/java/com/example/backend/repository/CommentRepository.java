package com.example.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Comment;

@Transactional(readOnly = true)
public interface CommentRepository extends JpaRepository<Comment, Long> {
}
