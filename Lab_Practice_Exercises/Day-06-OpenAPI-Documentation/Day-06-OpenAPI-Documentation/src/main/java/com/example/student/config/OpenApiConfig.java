package com.example.student.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI studentApiInfo(){
        return new OpenAPI().info(new Info()
            .title("Student Management API")
            .version("1.0.0")
            .description("REST API for managing student records. Use the endpoints below to create, read, update and delete students.")
            .contact(new Contact().name("Student API Team").email("api-support@example.com")));
    }
}
