package com.example.backend.repository;

import com.example.backend.entity.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Transactional(readOnly = true)
public interface ParticipationRepository extends JpaRepository<Participation,Long> {

    Optional<Participation> findByEvent_IdAndUser_Id(Long eventId, Long userId);

}
