package com.example.backend.controller.model;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class UserInfoRequestV0 {
    @NotEmpty(message = "firstName should not be empty")
    private String firstName;
    @NotEmpty(message = "LastName should not be empty")
    private String lastName;
    private String avatar;
}
