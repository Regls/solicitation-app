package com.tjtest.backend.infrastructure.mapper;

import com.tjtest.backend.domain.User;
import com.tjtest.backend.infrastructure.persistence.user.UserEntity;

public class UserMapper {

    public static User toDomain(UserEntity entity) {
        return new User(entity.getId(), entity.getKeycloakId(), entity.getOabNumber(), entity.getRole());
    }

    public static UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setKeycloakId(user.getKeycloakId());
        entity.setOabNumber(user.getOabNumber());
        entity.setRole(user.getRole());
        return entity;
    }
}
