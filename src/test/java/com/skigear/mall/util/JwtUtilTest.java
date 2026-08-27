package com.skigear.mall.util;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtUtilTest {
    @Test
    void shouldGenerateAndParseToken() {
        JwtUtil jwtUtil = new JwtUtil("ski-gear-mall-demo-secret-key-please-change-in-production", 24L);

        String token = jwtUtil.generateToken(7L, "snow_user", 0);
        Claims claims = jwtUtil.parseToken(token);

        assertEquals("7", claims.getSubject());
        assertEquals("snow_user", claims.get("username", String.class));
        assertEquals(0, claims.get("role", Integer.class));
    }
}
