package com.tjtest.backend.interfaces.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/public/confirm-email")
public class ConfirmEmailController {

    private final RestClient restClient;

    @Value("${keycloak.admin.server-url}")
    private String serverUrl;

    @Value("${keycloak.admin.realm}")
    private String realm;

    public ConfirmEmailController(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @PostMapping
    public ResponseEntity<Void> confirm(@RequestParam String key) {
        String keycloakUrl = serverUrl + "/realms/" + realm +
            "/login-actions/action-token" +
            "?key=" + key +
            "&client_id=tj_test_client" +
            "&redirect_uri=http://localhost:4200/confirm-email";

        restClient.get()
            .uri(keycloakUrl)
            .retrieve()
            .toBodilessEntity();

        return ResponseEntity.ok().build();
    }
}
