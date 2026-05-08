package com.tjtest.backend.interfaces.dto.register;

public record RegisterRequest (
    String firstName,
    String lastName,
    String username,
    String password,
    String email,
    String oabNumber
) {}
