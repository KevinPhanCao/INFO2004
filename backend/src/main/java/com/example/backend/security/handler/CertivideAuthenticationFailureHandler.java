package com.example.backend.security.handler;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import com.example.backend.exception.ErrorEnum;
import com.example.backend.http.RestResult;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CertivideAuthenticationFailureHandler implements AuthenticationFailureHandler {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException exception) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_OK); // 调用sendError之后就不能再写了，所以要用setStatus
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        logger.error("", exception);
        RestResult<?> result = new RestResult<>(ErrorEnum.AUTHENTICATION_FAILED.getCode(), exception.getMessage());
        mapper.writeValue(response.getOutputStream(), result);
    }
}
