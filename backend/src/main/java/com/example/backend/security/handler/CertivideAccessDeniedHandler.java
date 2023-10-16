package com.example.backend.security.handler;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import com.example.backend.exception.ErrorEnum;
import com.example.backend.http.RestResult;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CertivideAccessDeniedHandler implements AccessDeniedHandler {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final RestResult<?> result = new RestResult<>(ErrorEnum.HTTP_FORBIDDEN);

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
            AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        mapper.writeValue(response.getOutputStream(), result);
        logger.error("", accessDeniedException);
    }
}
