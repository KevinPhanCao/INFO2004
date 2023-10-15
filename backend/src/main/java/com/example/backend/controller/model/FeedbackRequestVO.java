package com.example.backend.controller.model;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.example.backend.constant.FeedbackType;

import lombok.Data;

@Data
public class FeedbackRequestVO {
    @NotEmpty(message = "content should not be empty")
    private String content;
    @NotNull
    private FeedbackType type;
}
