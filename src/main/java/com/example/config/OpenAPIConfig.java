package com.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

        @Bean
        public OpenAPI customOpenAPI() {
                return new OpenAPI()
                                .info(new Info()
                                                .title("Student–Teacher Management API")
                                                .version("2.0.0")
                                                .description("REST API for managing teachers, students, and academic performance analytics")
                                                .contact(new Contact()
                                                                .name("Suraj S")
                                                                .email("suraj.dev@example.com"))
                                                .license(new License()
                                                                .name("IT")));
        }
}
