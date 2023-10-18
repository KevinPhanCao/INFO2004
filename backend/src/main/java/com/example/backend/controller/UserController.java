package com.example.backend.controller;

import javax.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.controller.model.OrganizationSignupRequestVO;
import com.example.backend.controller.model.UserSignupRequestVO;
import com.example.backend.entity.Organization;
import com.example.backend.entity.User;
import com.example.backend.service.OrganizationService;
import com.example.backend.service.RoleService;
import com.example.backend.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private OrganizationService organizationService;
    @Autowired
    private RoleService roleService;

    @PostMapping("/signup/individual")
    public void signupUser(@Valid @RequestBody UserSignupRequestVO requestVO) {
        User user = new User();
        BeanUtils.copyProperties(requestVO, user);
        userService.signup(user);
    }

    @PostMapping("/signup/organization")
    public void signupOrganization(@Valid @RequestBody OrganizationSignupRequestVO requestVO) {
        Organization organization = new Organization();
        BeanUtils.copyProperties(requestVO, organization);
        User user = new User();
        BeanUtils.copyProperties(requestVO, user);
        organizationService.signup(organization, user);
    }
}
