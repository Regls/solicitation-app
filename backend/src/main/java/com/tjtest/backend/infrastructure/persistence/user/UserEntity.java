package com.tjtest.backend.infrastructure.persistence.user;

import com.tjtest.backend.domain.UserRole;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "keycloak_id", nullable = false, unique = true)
    private String keycloakId;

    @Column(name = "oab_number")
    private String oabNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    public UserEntity() {}

    public Long getId() { return id; }
    public String getKeycloakId() { return keycloakId; }
    public String getOabNumber() { return oabNumber; }
    public UserRole getRole() { return role; }

    public void setId(Long id) { this.id = id; }
    public void setKeycloakId(String keycloakId) { this.keycloakId = keycloakId; }
    public void setOabNumber(String oabNumber) { this.oabNumber = oabNumber; }
    public void setRole(UserRole role) { this.role = role; }
}
