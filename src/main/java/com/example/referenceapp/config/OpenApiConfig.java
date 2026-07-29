package com.example.referenceapp.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  @Bean
  OpenAPI openAPI() {
    final String schemeName = "basicAuth";
    return new OpenAPI()
        .info(
            new Info()
                .title("reference-app API")
                .description("API du projet de référence Spring Boot")
                .version("0.1.0"))
        .components(
            new Components()
                .addSecuritySchemes(
                    schemeName,
                    new SecurityScheme()
                        .name(schemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("basic")))
        .addSecurityItem(new SecurityRequirement().addList(schemeName));
  }
}
