package com.example.backend.controller;

import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.service.ParticipationService;
import com.example.backend.service.UserService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/participation")

public class ParticipationController {

    @Autowired
    private ParticipationService participationService;

    @GetMapping("/insert")
    public void participation(@Parameter(hidden = true) com.example.backend.security.user.User user, @RequestParam Long eventId){
        if(!participationService.participation(user.getUser(),eventId))
            throw new BackendException(ErrorEnum.ERROR, "participation failed");
    }


}
