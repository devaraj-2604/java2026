package com.example.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    public void setUp() {
        authService = new AuthService();
    }

    @Test
    public void testAuthenticate_ValidCredentials() {
        String username = "validUser";
        String password = "validPassword";
        // Assuming a method to add a user for testing purposes
        authService.addUser(username, password); // This method should be implemented in AuthService

        boolean result = authService.authenticate(username, password);
        assertTrue(result, "Authentication should succeed for valid credentials");
    }

    @Test
    public void testAuthenticate_InvalidCredentials() {
        String username = "invalidUser";
        String password = "invalidPassword";

        boolean result = authService.authenticate(username, password);
        assertFalse(result, "Authentication should fail for invalid credentials");
    }

    @Test
    public void testAuthenticate_EmptyCredentials() {
        boolean result = authService.authenticate("", "");
        assertFalse(result, "Authentication should fail for empty credentials");
    }
}