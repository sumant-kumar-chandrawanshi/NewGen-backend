package com.example.w3schools_backend;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Saare endpoints ke liye (like /api/tutorials)
                .allowedOrigins("http://localhost:5173") // Sirf aapke React app ko allow karega
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Saare common methods allow karein
                .allowedHeaders("*") // Saare headers allow karein
                .allowCredentials(true);
    }
}
