package com.example.backend.security.handler;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.MediaType;
import org.springframework.security.web.session.InvalidSessionStrategy;
import org.springframework.util.StringUtils;

import com.example.backend.exception.ErrorEnum;
import com.example.backend.http.RestResult;
import com.fasterxml.jackson.databind.ObjectMapper;


public class CertivideInvalidSessionStrategy implements InvalidSessionStrategy {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final RestResult<?> result = new RestResult<>(ErrorEnum.HTTP_UNAUTHORIZED);
    private final List<String> cookieNamesToClear;

    public CertivideInvalidSessionStrategy(String... cookieNamesToClear) {
        this.cookieNamesToClear = Arrays.asList(cookieNamesToClear);
    }

    @Override
    public void onInvalidSessionDetected(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        for (String cookieName : cookieNamesToClear) {
            Cookie cookie = new Cookie(cookieName, null);
            String contextPath = request.getContextPath();
            String cookiePath = StringUtils.hasText(contextPath) ? contextPath : "/";
            cookie.setPath(cookiePath);
            cookie.setMaxAge(0);
            cookie.setSecure(request.isSecure());
            response.addCookie(cookie);
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        mapper.writeValue(response.getOutputStream(), result);
    }
}
