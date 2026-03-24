package com.quickbite.secuirty;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // IMPORTANT: For HS256, the key MUST be at least 256 bits (32 characters).
    // Your current key is exactly 32 chars, but adding a few more makes it safer.
    private final String SECRET = "mysecretkeymysecretkeymysecretkey_extra_length";

    private Key getSignKey() {
        // Convert string to bytes using UTF_8 to avoid OS-specific encoding issues
        byte[] keyBytes = SECRET.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        // parserBuilder() is the thread-safe way to parse in newer JJWT versions
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            // If getClaims fails (expired or tampered), it throws an exception
            return (username.equals(userDetails.getUsername())&& !isTokenExpired(token));
        } catch (Exception e) {
            // Log this to see why it failed (ExpiredJwtException, etc.)
            System.out.println("Token validation failed: " + e.getMessage());
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
}