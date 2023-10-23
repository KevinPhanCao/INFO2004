package com.example.backend.controller.model;

import com.example.backend.entity.Event;
import com.example.backend.entity.User;
import lombok.Data;

@Data
public class ParticipationResponseV0 {
    private Long id;
    private String status;
    private Long userId;
    private EventResponseVO responseVO;
}
