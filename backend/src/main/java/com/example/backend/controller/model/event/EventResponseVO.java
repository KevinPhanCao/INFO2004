package com.example.backend.controller.model.event;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class EventResponseVO {
    private Long id;
    private String name;
    private String description;
    private String location;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private String keyword;
    private int allowedSize;
    private Double latitude;
    private Double longitude;
    private String picture;

    //单独处理
    private String categoryName;
    private int numParticipation;
    private String publisherName;
    private Long publisherId;
    private String publisherAvatar;
    private boolean valid;
    private Long categoryId;
    private String detail;
}
