package com.example.event.eventhorizon.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.core.converter.ModelConverter;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.core.jackson.ModelResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SwaggerConfiguration {

    private final ObjectMapper objectMapper;

    public void configureSwagger() {
        ModelConverters.getInstance().addConverter(new ModelResolver(objectMapper));
    }
}
