package com.tjtest.backend.domain;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByKeycloakId(String keycloakId);
}
