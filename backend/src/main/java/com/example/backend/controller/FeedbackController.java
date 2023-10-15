package com.example.backend.controller;

import java.time.LocalDateTime;

import javax.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.controller.model.FeedbackRequestVO;
import com.example.backend.entity.Feedback;
import com.example.backend.security.user.User;
import com.example.backend.service.FeedbackService;

import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/feedbacks")
    public void createFeedback(@Parameter(hidden = true) User user,
            @Valid @RequestBody FeedbackRequestVO requestVO) {
        Feedback feedback = new Feedback();
        BeanUtils.copyProperties(requestVO, feedback);
        feedback.setTimestamp(LocalDateTime.now());
        feedback.setUser(user.getUser());
        feedbackService.save(feedback);
    }
}
