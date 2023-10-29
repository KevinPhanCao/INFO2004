package com.example.backend.controller;

import java.util.concurrent.ConcurrentHashMap;

import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.controller.model.ForgetPasswordRequestVO;
import com.example.backend.controller.model.ResetPasswordRequestVO;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.service.UserService;
import com.example.backend.util.MailClient;
import com.example.backend.util.VerifyCodeUtils;

@RestController
@RequestMapping("/password")
public class PasswordController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final ConcurrentHashMap<String, String> codes = new ConcurrentHashMap<>();
    @Autowired
    private MailClient mailClient;
    @Autowired
    private UserService userService;

    @PostMapping("/forget")
    public void forgetPassword(@Valid @RequestBody ForgetPasswordRequestVO requestVO) {
        if (userService.findByEmail(requestVO.getEmail()).isEmpty()) {
            throw new BackendException(ErrorEnum.ERROR, "Email not found");
        }
        String code = VerifyCodeUtils.generateToken(4);
        codes.put(requestVO.getEmail(), code);
        mailClient.sendMail(requestVO.getEmail(), "Password Reset", "Verify Code: " + code);
    }

    @PostMapping("/reset")
    public void resetPassword(@Valid @RequestBody ResetPasswordRequestVO requestVO) {
        String code = requestVO.getCode();
        String email = requestVO.getEmail();
        if (StringUtils.isEmpty(codes.get(email))) {
            throw new BackendException(ErrorEnum.ERROR, "Wrong verify code");
        }
        if (!codes.get(email).equalsIgnoreCase(code)) {
            throw new BackendException(ErrorEnum.ERROR, "Wrong verify code");
        }
        userService.findByEmail(email).ifPresentOrElse(user -> {
            user.setPassword(requestVO.getPassword());
            userService.save(user);
        }, () -> {
            throw new BackendException(ErrorEnum.ERROR, "Email not found");
        });
        codes.remove(email);
    }
}
