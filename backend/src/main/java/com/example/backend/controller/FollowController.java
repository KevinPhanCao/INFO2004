package com.example.backend.controller;

import com.example.backend.entity.Follow;
import com.example.backend.repository.FollowRepository;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/follow")
public class FollowController {

    @Autowired
    private FollowRepository followRepository;

    @GetMapping("/is")
    public boolean isFollow(@Parameter(hidden = true) com.example.backend.security.user.User user,Long followedId){
        Optional<Follow> byFollower_idAndFollowed_id = followRepository.findByFollower_IdAndFollowed_Id(user.getUser().getId(), followedId);
        if(byFollower_idAndFollowed_id.isPresent())
            return true;
        else
            return false;

    }

    @GetMapping("/num")
    public int numFollow(@Parameter(hidden = true) com.example.backend.security.user.User user){
        List<Follow> allByFollowed_id = followRepository.findAllByFollowed_Id(user.getUser().getId());
        return allByFollowed_id.size();
    }



}
