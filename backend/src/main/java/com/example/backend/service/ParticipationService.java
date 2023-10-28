package com.example.backend.service;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.Participation;
import com.example.backend.entity.User;

import java.util.List;

public interface ParticipationService {
    boolean participation(User user, Long eventId);

    List<Participation> findParticipations(User user, String status);

    void updateStatus(String status,Long eventId, Long userId);

    boolean isParticipated(Long userId, Long eventId);


}
