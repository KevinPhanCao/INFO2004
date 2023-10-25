package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class ForgetPasswordRequestVO {
    @NotEmpty(message = "email should not be empty")
    private String email;
}
