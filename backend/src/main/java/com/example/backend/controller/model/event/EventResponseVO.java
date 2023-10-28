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
    private int allowedSize;//这个是最大人数
    private Double latitude;
    private Double longitude;
    private String picture;

    //单独处理
    private String categoryName;
    private int numParticipation;//这个是参与了的人数
    private String publisherName;
    private Long publisherId;
    private String publisherAvatar;

}
