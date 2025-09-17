package com.fitness.tracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {
    
    @Value("${server.port:8080}")
    private String serverPort;
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fitness Tracker RESTful API")
                        .description("""
                                A comprehensive RESTful API for managing fitness tracking, workout plans, and activity logs.
                                
                                ## Features:
                                - **User Management**: Complete CRUD operations for user accounts with role-based access
                                - **Workout Plan Management**: Create, update, and manage workout plans with difficulty levels
                                - **Activity Logging**: Track daily activities with detailed metrics and progress monitoring
                                - **Security**: Basic authentication with Spring Security and role-based authorization
                                
                                ## Authentication:
                                This API uses Basic Authentication. Your browser will prompt for credentials when accessing protected endpoints.
                                
                                **Sample Credentials:**
                                - **Admin**: Username: `admin`, Password: `password123`
                                - **User**: Username: `john_doe`, Password: `password123`
                                - **User**: Username: `jane_smith`, Password: `password123`
                                - **User**: Username: `mike_wilson`, Password: `password123`
                                - **User**: Username: `sarah_johnson`, Password: `password123`
                                
                                **Note**: All users use the password `password123` for testing convenience.
                                
                                ## Role-Based Access:
                                - **ADMIN**: Full access to all endpoints and user data
                                - **USER**: Access to own data only (user-specific endpoints)
                                
                                ## API Usage:
                                1. Create a user account (public endpoint)
                                2. Use Basic Auth with your credentials
                                3. Access user-specific endpoints with your user ID
                                4. Admin users can access all endpoints
                                
                                ## Available URLs:
                                - **Swagger UI**: http://localhost:%s/swagger-ui.html
                                - **API Docs**: http://localhost:%s/v3/api-docs
                                - **API Base**: http://localhost:%s/api/
                                
                                ## Database:
                                - MySQL database with credentials: admin / pass@123
                                - Database name: fitness_tracker
                                - Pre-populated with sample users and data
                                
                                ## Sample Users Available:
                                - **Admin**: admin@fitnesstrack.com
                                - **Users**: john.doe@email.com, jane.smith@email.com, etc.
                                """.formatted(serverPort, serverPort, serverPort))
                        .version("1.0.0"));
    }
}
