package com.example.backend.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.example.backend.constant.FeedbackType;
import com.example.backend.entity.converter.FeedbackTypeConverter;
import lombok.Data;

@Table(name = "feedback")
@Entity
@Data
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Convert(converter = FeedbackTypeConverter.class)
    @Column(name = "type")
    private FeedbackType type;
    @Column(name = "content")
    private String content;
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    @JoinColumn(name = "user_id")
    @ManyToOne
    private User user;

}
