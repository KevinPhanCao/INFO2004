package com.example.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GoogleMapsConfig {

    @Value("${google.maps.apikey}")
    private String apiKey;

    public String getApiKey() {
        return apiKey;
    }
}
