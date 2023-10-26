package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

@Table(name = "event")
@Entity
@Data
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "location")
    private String location;
    @Column(name = "latitude")
    private Double latitude;
    @Column(name = "longitude")
    private Double longitude;
    @Column(name = "start_time")
    private LocalDateTime startTime;
    @Column(name = "end_time")
    private LocalDateTime endTime;
    @Column(name = "keywords")
    private String keyword;
    @Column(name = "allowed_size")
    private int allowedSize;
    @Column(name = "detail")
    private String detail;
    @Column(name = "picture")
    private String picture;
    @JoinColumn(name = "category_id")
    @ManyToOne
    private EventCategory category;
    @JoinColumn(name = "publisher_id")
    @ManyToOne
    private User user;
    @OneToMany(mappedBy = "event", fetch = FetchType.LAZY)
    private Set<Comment> comments;
    @OneToMany(mappedBy = "event", fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<Participation> participations = new HashSet<>();

}
