package com.tjtest.backend.infrastructure.security;

import com.tjtest.backend.domain.User;
import com.tjtest.backend.domain.UserRepository;
import com.tjtest.backend.interfaces.dto.register.RegisterRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class KeycloakAdminService {

    private final RestClient restClient;
    private final KeycloakAdminProperties properties;
    private final UserRepository userRepository;

    public KeycloakAdminService(RestClient.Builder builder, KeycloakAdminProperties properties, UserRepository userRepository) {
        this.restClient = builder.build();
        this.properties = properties;
        this.userRepository = userRepository;
    }

    public void createUser(RegisterRequest request) {
        String token = getAdminToken();
        String baseUrl = properties.serverUrl() + "/admin/realms/" + properties.realm();

        Map<String, Object> userRepresentation = Map.of(
            "username", request.username(),
            "email", request.email(),
            "firstName", request.firstName(),
            "lastName", request.lastName(),
            "enabled", true,
            "credentials", List.of(Map.of(
                "type", "password",
                "value", request.password(),
                "temporary", false
            )),
            "requiredActions", List.of("VERIFY_EMAIL")
        );

        ResponseEntity<Void> response = restClient.post()
            .uri(baseUrl + "/users")
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .body(userRepresentation)
            .retrieve()
            .toBodilessEntity();

        String location = response.getHeaders().getFirst("Location");
        String userId = location.substring(location.lastIndexOf("/") + 1);

        User user = User.create(userId, request.oabNumber());
        if (user.isAdv()) {
            assignRole(token, baseUrl, userId, properties.advRoleId(), "ADV");
        } else {
            assignRole(token, baseUrl, userId, properties.userRoleId(), "USER");
        }
        userRepository.save(user);

        sendVerificationEmail(token, baseUrl, userId);
    }

    private void sendVerificationEmail(String token, String baseUrl, String userId) {
        restClient.put()
            .uri(baseUrl + "/users/" + userId + "/send-verify-email?redirect_uri=http://localhost:4200/confirm-email&client_id=tj_test_register_client")
            .header("Authorization", "Bearer " + token)
            .retrieve()
            .toBodilessEntity();
    }

    private void assignRole(String token, String baseUrl, String userId, String roleId, String roleName) {
        Map<String, Object> role = Map.of("id", roleId, "name", roleName);
        restClient.post()
            .uri(baseUrl + "/users/" + userId + "/role-mappings/realm")
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .body(List.of(role))
            .retrieve()
            .toBodilessEntity();
    }

    private String getAdminToken() {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "client_credentials");
        form.add("client_id", properties.clientId());
        form.add("client_secret", properties.clientSecret());

        Map<?, ?> response = restClient.post()
            .uri(properties.serverUrl() + "/realms/" + properties.realm() + "/protocol/openid-connect/token")
            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
            .body(form)
            .retrieve()
            .body(Map.class);

        return (String) response.get("access_token");
    }
}
