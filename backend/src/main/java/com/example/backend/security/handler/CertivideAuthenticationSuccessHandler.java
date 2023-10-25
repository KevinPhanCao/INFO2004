package com.example.backend.security.handler;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.example.backend.http.RestResult;
import com.example.backend.security.user.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class CertivideAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        Map<String, Object> map = mapper.convertValue(authentication.getPrincipal(), new TypeReference<>() {
        });
        map.remove("password");
        User user = (User) authentication.getPrincipal();
        if (user.getUser().getOrganization() != null) {
            map.put("organizationName", user.getUser().getOrganization().getName());
        } else {
            map.put("organizationName", null);
        }
        mapper.writeValue(response.getOutputStream(), new RestResult<>(map));
    }
}
