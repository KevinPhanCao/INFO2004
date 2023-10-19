package com.example.backend.repository;

import com.example.backend.entity.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
public interface ParticipationRepository extends JpaRepository<Participation,Long> {
}
