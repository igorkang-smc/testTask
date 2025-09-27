package com.example.testtask.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Test Task API",
                version = "v1",
                description = "Interactive documentation for the Test Task service endpoints."
        )
)
public class OpenApiConfig {
}
