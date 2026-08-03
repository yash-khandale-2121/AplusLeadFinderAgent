package com.aplus.leadhunter.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilsTest {

    private JwtUtils jwtUtils;

    @BeforeEach
    void setUp() {
        jwtUtils = new JwtUtils();
        // Set a random valid base64 256-bit key for testing
        ReflectionTestUtils.setField(jwtUtils, "jwtSecret", "1234567890123456789012345678901234567890123456789012345678901234");
        ReflectionTestUtils.setField(jwtUtils, "jwtAccessExpiryMs", 900000);
        ReflectionTestUtils.setField(jwtUtils, "jwtRefreshExpiryMs", 604800000);
    }

    @Test
    void shouldGenerateAndValidateToken() {
        String username = "test@example.com";
        String token = jwtUtils.generateAccessTokenFromUsername(username);

        assertNotNull(token);
        assertTrue(jwtUtils.validateJwtToken(token));
        assertEquals(username, jwtUtils.getUserNameFromJwtToken(token));
    }
}
