package com.example.backend.entity;

import com.example.backend.entity.converter.ParticipationStatusConverter;
import com.example.backend.entity.converter.UserActivityLogActionTypeConverter;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
@Table(name="user_activity_log")
public class UserActivityLog implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "action_type")
    @Convert(converter = UserActivityLogActionTypeConverter.class)
    private String actionType;
    @Column(name = "description")
    private String description;
    @Column(name = "ip")
    private String ip;
    @Column(name = "user_id")
    private Long userId;


}
