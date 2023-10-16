package com.example.backend.entity;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.converter.ParticipationStatusConverter;
import lombok.Data;

@Table(name = "participation")
@Entity
@Data
public class Participation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "status")
    @Convert(converter = ParticipationStatusConverter.class)
    private ParticipationStatus status;
    @JoinColumn(name = "user_id")
    @ManyToOne
    private User user;
    @JoinColumn(name = "event_id")
    @ManyToOne
    private Event event;

}
