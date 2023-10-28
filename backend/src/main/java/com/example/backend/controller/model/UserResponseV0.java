package com.example.backend.controller.model;

import lombok.Data;

@Data
public class UserResponseV0 {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String avatar;
    private String org_name;
    private String org_address;
    private String org_phone;
    private int sexual;
    private boolean individual;
}
