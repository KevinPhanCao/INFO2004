package com.example.backend.repository;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public interface ParticipationRepository extends JpaRepository<Participation,Long> {

    Optional<Participation> findByEvent_IdAndUser_Id(Long eventId, Long userId);

    List<Participation> findAllByUser_Id(Long userId);

    List<Participation> findAllByUser_IdAndStatus(Long userId, ParticipationStatus status);

    @Transactional
    void deleteByUser_IdAndEvent_Id(Long userId, Long eventId);

    List<Participation> findAllByEvent_Id(Long eventId);

    List<Participation> findAllByEvent_IdOrderByEvent_IdDesc(Long eventId);
}
