package com.example.backend.controller;

import javax.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.backend.controller.model.UserSignupRequestVO;
import com.example.backend.entity.User;
import com.example.backend.service.OrganizationService;
import com.example.backend.service.RoleService;
import com.example.backend.service.UserService;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private OrganizationService organizationService;
    @Autowired
    private RoleService roleService;

    @PostMapping("/signup")
    public void signup(@Valid @RequestBody UserSignupRequestVO requestVO) {
        User user = new User();
        BeanUtils.copyProperties(requestVO, user);
        if (requestVO.getOrgId() != null) {
            organizationService.findById(requestVO.getOrgId()).ifPresent(user::setOrganization);
        }
        if (requestVO.getRoleId() != null) {
            roleService.findById(requestVO.getRoleId()).ifPresent(user::setRole);
        }
        userService.saveUser(user);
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
        if (optionalUser.isPresent()) {
            return ResponseEntity.ok(optionalUser.get().getAvatar());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
