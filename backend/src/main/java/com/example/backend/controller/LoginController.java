package com.example.backend.controller;

import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.annotation.RawResponse;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.util.VerifyCodeUtils;

import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/login")
public class LoginController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @RawResponse
    @GetMapping("/captcha")
    public void getVerifyCode(@Parameter(hidden = true) HttpServletResponse response,
            @Parameter(hidden = true) HttpSession session) {
        int width = 120;
        int height = 30;
        String generateToken = VerifyCodeUtils.generateToken(4);
        session.setAttribute("captcha", generateToken);
        BufferedImage image = VerifyCodeUtils.generateTokenImage(width, height, generateToken);
        try {
            response.setContentType("image/jpeg");
            response.setHeader("Pragma", "no-cache");
            response.setHeader("Cache-Control", "no-cache");
            response.setDateHeader("Expires", 0);
            ImageIO.write(image, "JPEG", response.getOutputStream());
        } catch (Exception ex) {
            logger.error("Captcha generation failed", ex);
            throw new BackendException(ErrorEnum.SYSTEM_ERROR);
        }
    }

}
