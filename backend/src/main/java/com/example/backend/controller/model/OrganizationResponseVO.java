package com.example.backend.controller.model;

import com.example.backend.constant.OrganizationStatus;

import lombok.Data;

@Data
public class OrganizationResponseVO {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private OrganizationStatus status;
}
