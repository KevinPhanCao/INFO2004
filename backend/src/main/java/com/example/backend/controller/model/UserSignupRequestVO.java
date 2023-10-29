package com.example.backend.controller.model;

import java.time.LocalDateTime;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonFormat;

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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime birth;
    private int sex;
}
