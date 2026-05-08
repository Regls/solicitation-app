package com.tjtest.backend.infrastructure.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.OAuthFlow;
import io.swagger.v3.oas.models.security.OAuthFlows;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String issuerUri;

    @Bean
    public OpenAPI openAPI() {
        String tokenUrl = issuerUri + "/protocol/openid-connect/token";

        return new OpenAPI()
            .info(new Info()
                .title("Solicitation Management API")
                .version("1.0")
                .description("API for tj-test")
            )
            .components(new Components()
                .addSecuritySchemes("keycloak",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.OAUTH2)
                        .description("Keycloak OAuth2 Authentication")
                        .flows(new OAuthFlows()
                            .password(new OAuthFlow()
                                .tokenUrl(tokenUrl)
                            )
                        )
                )
            )
            .security(List.of(new SecurityRequirement().addList("keycloak")));
    }
}