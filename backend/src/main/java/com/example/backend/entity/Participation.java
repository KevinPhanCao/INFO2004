package com.example.backend.entity;

import javax.persistence.*;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.converter.ParticipationStatusConverter;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Table(name = "participation")
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Data
public class Participation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @EqualsAndHashCode.Include
    private Long id;
    @Column(name = "status")
    @Convert(converter = ParticipationStatusConverter.class)
    private ParticipationStatus status;
    @JoinColumn(name = "user_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
    @JoinColumn(name = "event_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Event event;

}
