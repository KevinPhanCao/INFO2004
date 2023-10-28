package com.example.backend.repository;

import com.example.backend.entity.Event;
import com.example.backend.entity.Follow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public interface FollowRepository extends JpaRepository<Follow,Long> {

    Optional<Follow> findByFollower_IdAndFollowed_Id(Long followerId, Long followedId);

    List<Follow> findAllByFollower_Id(Long followerId);

    List<Follow> findAllByFollowed_Id(Long followedId);
}
