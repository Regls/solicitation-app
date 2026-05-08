package com.tjtest.backend.domain;

public class User {

    private final Long id;
    private final String keycloakId;
    private final String oabNumber;
    private final UserRole role;

    public User(Long id, String keycloakId, String oabNumber, UserRole role) {
        this.id = id;
        this.keycloakId = keycloakId;
        this.oabNumber = oabNumber;
        this.role = role;
    }

    public static User create(String keycloakId, String oabNumber) {
        boolean isAdv = oabNumber != null && oabNumber.matches("^[A-Z]{2}\\d{4,6}$");
        return new User(null, keycloakId, isAdv ? oabNumber : null, isAdv ? UserRole.ADV : UserRole.USER);
    }

    public Long getId() { return id; }
    public String getKeycloakId() { return keycloakId; }
    public String getOabNumber() { return oabNumber; }
    public UserRole getRole() { return role; }
    public boolean isAdv() { return role == UserRole.ADV; }
}
