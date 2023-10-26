package com.example.backend.controller.model;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;

@Data
public class UserInfoRequestV0 {
    @NotEmpty(message = "firstName should not be empty")
    private String firstName;
    @NotEmpty(message = "LastName should not be empty")
    private String lastName;
    @NotEmpty(message = "sex should not be empty")
    private LocalDateTime birth;
    @NotEmpty(message = "birth should not be empty")
    private int sex;

    private String avatar;
}
