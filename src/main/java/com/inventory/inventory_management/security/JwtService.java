
package com.inventory.inventory_management.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    // Secret key used to sign JWT tokens
    private final SecretKey secretKey = Keys.hmacShaKeyFor(
        "MyInventoryProjectSecretKeyForJWT2026Secure123456"
            .getBytes()
    );

    // Token validity: 24 hours
    private final long expirationTime = 1000 * 60 * 60 * 24;

    // Generate JWT token
    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(secretKey)
                .compact();
    }

    // Extract email from token
    public String extractEmail(String token) {

        return extractAllClaims(token).getSubject();
    }

    // Validate and extract token claims
    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Check token validity
    public boolean isTokenValid(String token, String email) {

        try {
            String tokenEmail = extractEmail(token);

            return tokenEmail.equals(email)
                    && extractAllClaims(token).getExpiration()
                            .after(new Date());

        } catch (Exception e) {
            return false;
        }
    }
}
