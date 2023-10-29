package com.example.backend.controller;

import javax.validation.Valid;

import com.example.backend.controller.model.UserIdResponseVO;
import com.example.backend.controller.model.UserInfoRequestV0;
import com.example.backend.controller.model.UserResponseV0;
import com.example.backend.entity.Follow;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.repository.FollowRepository;
import com.example.backend.repository.UserRepository;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.example.backend.controller.model.UserSignupRequestVO;
import com.example.backend.entity.User;
import com.example.backend.service.OrganizationService;
import com.example.backend.service.RoleService;
import com.example.backend.service.UserService;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;

import java.util.Collections;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private OrganizationService organizationService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FollowRepository followRepository;


    @PostMapping("/signup/individual")
    public UserIdResponseVO signupUser(@Valid @RequestBody UserSignupRequestVO requestVO) {
        User user = new User();
        BeanUtils.copyProperties(requestVO, user);
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BackendException(ErrorEnum.ERROR, "Email is already in use");
        }
        if (user.getAvatar() == null || user.getAvatar().isEmpty()) {
            user.setAvatar("http://localhost:8080/AvatarUploads/default_avatar.png");
        }
        user = userService.signup(user);
        UserIdResponseVO responseVO = new UserIdResponseVO();
        responseVO.setId(user.getId());
        Authentication authentication = UsernamePasswordAuthenticationToken.authenticated(
                new com.example.backend.security.user.User(user), user.getPassword(),
                Collections.emptySet());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return responseVO;
    }

    @PostMapping("/signup/organization")
    public UserIdResponseVO signupOrganization(@Valid @RequestBody UserSignupRequestVO requestVO) {
        User user = new User();
        BeanUtils.copyProperties(requestVO, user);
        user = userService.signup(user);
        UserIdResponseVO responseVO = new UserIdResponseVO();
        responseVO.setId(user.getId());
        Authentication authentication = UsernamePasswordAuthenticationToken.authenticated(
                new com.example.backend.security.user.User(user), user.getPassword(),
                Collections.emptySet());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return responseVO;
    }

    @PostMapping("/update")
    public void updateInfo(@Valid @RequestBody UserInfoRequestV0 requestV0,@Parameter(hidden = true) com.example.backend.security.user.User user){
        User user1 = new User();
        BeanUtils.copyProperties(user.getUser(),user1);
        user1.setFirstName(requestV0.getFirstName());
        user1.setLastName(requestV0.getLastName());
        user1.setAvatar(requestV0.getAvatar());
        userRepository.save(user1);
    }

    @GetMapping
    public UserResponseV0 getUser(Long userId){
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isPresent()){
            User user = optionalUser.get();
            UserResponseV0 responseV0 = new UserResponseV0();
            BeanUtils.copyProperties(user,responseV0);
            responseV0.setSexual(user.getSex());
            if(user.getOrganization()!=null) {
                responseV0.setOrg_name(user.getOrganization().getName());
                responseV0.setOrg_address(user.getOrganization().getAddress());
                responseV0.setOrg_phone(user.getOrganization().getPhone());
                responseV0.setIndividual(false);
            }
            else
                responseV0.setIndividual(true);
            return responseV0;
        }
        else
            throw new BackendException(ErrorEnum.ERROR, "no such user id");
    }

    @GetMapping("/reset")
    public void resetPsw(@Parameter(hidden = true) com.example.backend.security.user.User user,String oldPsw, String newPsw){
        Optional<User> byId = userRepository.findById(user.getUser().getId());
        if(byId.isPresent()){
            if(!byId.get().getPassword().equals(oldPsw))
                throw new BackendException(ErrorEnum.ERROR,"wrong old psw");
            User user1 = new User();
            BeanUtils.copyProperties(user.getUser(),user1);
            user1.setPassword(newPsw);
            userRepository.save(user1);
        }
        else
            throw new BackendException(ErrorEnum.ERROR,"no such user");

    }




    @GetMapping("/follow")
    public void follow(@Parameter(hidden = true) com.example.backend.security.user.User user,Long followedId){
        Optional<User> followedUser = userRepository.findById(followedId);
        if(followedUser.isPresent()){
            Follow follow = new Follow();
            follow.setFollowed(followedUser.get());
            follow.setFollower(user.getUser());
            followRepository.save(follow);
        }
        else
            throw new BackendException(ErrorEnum.ERROR,"no such user");
    }

    @DeleteMapping("/follow")
    public void removeFollow(@Parameter(hidden = true) com.example.backend.security.user.User user,Long followedId){
        Optional<Follow> byFollower_idAndFollowed_id = followRepository.findByFollower_IdAndFollowed_Id(user.getUser().getId(), followedId);
        if(byFollower_idAndFollowed_id.isPresent()){
            followRepository.deleteById(byFollower_idAndFollowed_id.get().getId());
        }
        else
            throw new BackendException(ErrorEnum.ERROR,"remove failed");

    }

    @PutMapping("/{userId}/upload-avatar")
    public ResponseEntity<Void> uploadAvatar(@RequestParam("file") MultipartFile file, @PathVariable("userId") Long userId) {
        try {
            userService.uploadAvatar(userId, file);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/{userId}/avatar")
    public ResponseEntity<String> getUserAvatar(@PathVariable("userId") Long userId) {
        Optional<User> optionalUser = userService.findById(userId);
        //System.out.println(optionalUser.isPresent() + optionalUser.get().getAvatar());
        if (optionalUser.isPresent()) {
            return ResponseEntity.ok(optionalUser.get().getAvatar());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}



