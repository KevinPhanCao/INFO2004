package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Table(name = "User")
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @EqualsAndHashCode.Include
    private Long id;
    @Column(name = "email",unique = true)
    private String email;
    @Column(name = "password")
    private String password;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "avatar")
    private String avatar = "default_avatar.pgn";
    @Column(name = "birth")
    private LocalDateTime birth;
    @Column(name = "sex")//1 woman : 0 unknown 2:man
    private int sex;
    @OneToOne
    @JoinColumn(name = "org_id")
    private Organization organization;
    @OneToOne
    @JoinColumn(name = "role_id")
    private Role role;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<Participation> participations = new HashSet<>();

    @OneToMany(mappedBy = "follower")
    private List<Follow> followedUsers;

    @OneToMany(mappedBy = "followed")
    private List<Follow> followers;

}
