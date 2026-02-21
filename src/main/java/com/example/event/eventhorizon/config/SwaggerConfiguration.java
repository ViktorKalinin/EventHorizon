package com.example.event.eventhorizon.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI eventHorizonOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Event Horizon API")
                .version("v1")
                .description("Jira-like task management API")
                .contact(new Contact().name("Event Horizon Team").email("dev@eventhorizon.local"))
                .license(new License().name("Apache 2.0")));
    }
}
