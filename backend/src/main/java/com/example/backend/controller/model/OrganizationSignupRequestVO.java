package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class OrganizationSignupRequestVO {
    @NotEmpty(message = "email should not be empty")
    private String email;
    @NotEmpty(message = "password should not be empty")
    private String password;
    private String avatar;
    private String name;
    private String address;
    private String phone;
}
