package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class ResetPasswordRequestVO {
    @NotEmpty(message = "email should not be empty")
    private String email;
    @NotEmpty(message = "email should not be empty")
    private String password;
    @NotEmpty(message = "verify code should not be empty")
    private String code;
}
