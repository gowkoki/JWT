package com.example.JWT.Util;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    private final String SECRET_CODE = "your-very-long-secret-key-1234567890!";
    private final long EXPIRATION = 1000 * 60;
    private final Key SECRET_kEY = Keys.hmacShaKeyFor(SECRET_CODE.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String email) {
        try {
            return Jwts
                    .builder()
                    .setSubject(email)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                    .signWith(SECRET_kEY, SignatureAlgorithm.HS256)
                    .compact();

        } catch (JwtException e) {
            return null;

        }
    }

    public boolean isValidToken(String token) {
        return extractEmail(token) != null;
    }

    public String extractEmail(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(SECRET_kEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
