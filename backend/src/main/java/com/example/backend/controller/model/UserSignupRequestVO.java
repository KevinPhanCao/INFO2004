package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class UserSignupRequestVO {
    @NotEmpty(message = "email should not be empty")
    private String email;
    @NotEmpty(message = "password should not be empty")
    private String password;
    private String firstName;
    private String lastName;
    private String avatar;
    private Long orgId;
    private Long roleId; // student or institution
}
