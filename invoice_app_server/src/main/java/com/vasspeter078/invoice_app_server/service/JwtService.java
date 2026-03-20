package com.vasspeter078.invoice_app_server.service;

import com.vasspeter078.invoice_app_server.model.Role;
import com.vasspeter078.invoice_app_server.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class JwtService {

    private String secret = "j3vm9hg8934nb8das72f8afv9fgagvb9whfaa8aadsdf8hjeonm9bh8fqhnyzg3sy";

    private long expirationTime = 24 * 60 * 60 * 1000;

    private SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());

    public String generateToken(User user) {
        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("roles", roles)
                .claim("id", user.getId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token, User user) {
        String username = extractUsernameFromToken(token);
        return username.equals(user.getUsername()) && !isTokenExpired(token);
    }

    public String extractUsernameFromToken(String token) {
        JwtParser parser = Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build();
        String username = parser
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
        return username;
    }

    public boolean isTokenExpired(String token) {
        JwtParser parser = Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build();
        Date expirationDate = parser
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expirationDate.getTime() < System.currentTimeMillis();
    }

    public Set<String> extractRolesFromToken(String token) {
        JwtParser parser = Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build();
        Claims claims = parser
                .parseClaimsJws(token)
                .getBody();
        return new HashSet<>(claims.get("roles", List.class));
    }

}
