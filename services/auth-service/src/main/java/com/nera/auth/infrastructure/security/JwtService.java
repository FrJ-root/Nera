package com.nera.auth.infrastructure.security;

import com.nera.auth.domain.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.Claims;
import javax.crypto.SecretKey;

@ApplicationScoped
public class JwtService {

    // JWT secret is now externalized to environment variable
    @Inject
    @ConfigProperty(name = "jwt.secret")
    String secret;

    private Key key;
    private static final String ISSUER = "com.nera.auth";
    private static final long ACCESS_TOKEN_EXPIRATION = 3600_000; // 1 hour
    private static final long REFRESH_TOKEN_EXPIRATION = 86400_000 * 7; // 7 days

    @PostConstruct
    void init() {
        if (secret == null || secret.isEmpty()) {
            throw new RuntimeException("JWT Secret is not configured!");
        }
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(String.valueOf(user.getId()))
                .claim("email", user.getEmail())
                .claim("upn", user.getEmail())
                .claim("preferred_username", user.getEmail())
                .claim("role", user.getRole().toString())
                .claim("groups", java.util.List.of(user.getRole().toString()))
                .claim("companyId", user.getCompany().getId().toString())
                .issuer(ISSUER)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_EXPIRATION))
                .signWith(key)
                .compact();
    }

    public String generateRefreshToken(User user) {
        return Jwts.builder()
                .subject(String.valueOf(user.getId()))
                .claim("email", user.getEmail())
                .claim("type", "refresh")
                .issuer(ISSUER)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_EXPIRATION))
                .signWith(key)
                .compact();
    }

    public String generateToken(Long userId, String role) {
        return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("role", role)
                .claim("groups", java.util.List.of(role))
                .issuer(ISSUER)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_EXPIRATION))
                .signWith(key)
                .compact();
    }

    public Claims validateToken(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Key getKey() {
        return key;
    }

}
