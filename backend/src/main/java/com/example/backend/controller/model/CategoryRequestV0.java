package com.example.backend.controller.model;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class CategoryRequestV0 {
    @NotEmpty
    private Long id;
    @NotEmpty
    private String name;

    private Long parentCategoryId;
}
