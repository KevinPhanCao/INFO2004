package com.example.backend.controller.model;

import lombok.Data;

@Data
public class UserResponseV0 {
    private Long id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String avatar;
    private String organizationName;
    private String organizationAddress;
    private String organizationPhone;
    private int sex;
    private boolean individual;
}
