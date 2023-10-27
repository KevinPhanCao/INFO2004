package com.example.backend.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
@Table(name="follow")
public class Follow implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "follower_id")
    private User follower;  // 关注者

    @ManyToOne
    @JoinColumn(name = "followed_id")
    private User followed;  // 被关注者

}
