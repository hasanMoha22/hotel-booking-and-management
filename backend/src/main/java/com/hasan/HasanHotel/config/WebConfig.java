package com.hasan.HasanHotel.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadDir = Paths.get("uploads").toAbsolutePath().toString();
        String osName = System.getProperty("os.name").toLowerCase();
        
        // Handle Windows paths correctly
        String resourceLocation;
        if (osName.contains("win")) {
            // Windows: file:///C:/path/to/uploads/
            resourceLocation = "file:///" + uploadDir.replace("\\", "/") + "/";
        } else {
            // Linux/Mac: file:///path/to/uploads/
            resourceLocation = "file://" + uploadDir + "/";
        }
        
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(resourceLocation)
                .setCachePeriod(3600);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:7070", "http://127.0.0.1:3000", "http://127.0.0.1:7070")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
