package com.example.backend.service;

import com.example.backend.entity.User;

public interface ParticipationService {
    boolean participation(User user, Long eventId);
}
