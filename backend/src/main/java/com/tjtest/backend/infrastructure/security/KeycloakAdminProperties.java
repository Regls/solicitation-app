package com.tjtest.backend.infrastructure.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "keycloak.admin")
public record KeycloakAdminProperties(
    String serverUrl,
    String realm,
    String clientId,
    String clientSecret,
    String userRoleId,
    String advRoleId
) {}
