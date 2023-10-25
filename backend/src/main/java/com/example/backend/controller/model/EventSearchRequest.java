package com.example.backend.controller.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventSearchRequest {
    private String name;
    private String description;
    private String location;
    private LocalDateTime startTime;
    private String keyword;
    private String organizationName;
}
