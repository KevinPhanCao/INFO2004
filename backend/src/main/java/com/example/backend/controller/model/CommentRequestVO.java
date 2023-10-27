package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class CommentRequestVO {
    @NotNull(message = "rating should not be empty")
    private Integer rating;
    @NotEmpty(message = "content should not be empty")
    private String content;

    private Long eventId;
}
