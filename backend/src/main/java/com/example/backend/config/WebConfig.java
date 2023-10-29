package com.example.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/AvatarUploads/**")
                .addResourceLocations("file:backend/src/main/resources/public/AvatarUploads/");
        registry.addResourceHandler("/EventCoverUploads/**")
                .addResourceLocations("file:backend/src/main/resources/public/EventCoverUploads/");
    }


}