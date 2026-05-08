package com.tjtest.backend.interfaces.controller;

import com.tjtest.backend.infrastructure.security.KeycloakAdminService;
import com.tjtest.backend.interfaces.dto.register.RegisterRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/register")
public class RegisterController {

    private final KeycloakAdminService keycloakAdminService;

    public RegisterController(KeycloakAdminService keycloakAdminService) {
        this.keycloakAdminService = keycloakAdminService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@RequestBody RegisterRequest request) {
        keycloakAdminService.createUser(request);
    }
}
