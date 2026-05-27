package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring Boot Application Entry Point
 * This class bootstraps the Library Management System as a web application
 */
@SpringBootApplication(exclude = HibernateJpaAutoConfiguration.class)
public class LibraryManagementWebApp {
    
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM - WEB APPLICATION STARTING...     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
        
        SpringApplication.run(LibraryManagementWebApp.class, args);
        
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM - WEB APPLICATION STARTED!        ║");
        System.out.println("║                                                                ║");
        System.out.println("║   Analytics API Endpoint:                                      ║");
        System.out.println("║   📊 GET http://localhost:8080/api/analytics/report           ║");
        System.out.println("║                                                                ║");
        System.out.println("║   Access the endpoint in your browser or use:                  ║");
        System.out.println("║   curl http://localhost:8080/api/analytics/report             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Configure CORS to allow cross-origin requests
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
