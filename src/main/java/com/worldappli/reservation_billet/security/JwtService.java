package com.worldappli.reservation_billet.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

    private static final Logger log = LoggerFactory.getLogger(JwtService.class);
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 heure
    private static final String TYPE = "type";

    private final Key secretKey;

    /** Contenu utile d'un token valide. */
    public record Identite(CompteConnecte.Type type, String email) {}

    public JwtService(@Value("${app.jwt.secret:}") String secret) {
        if (secret.isBlank()) {
            log.warn("JWT_SECRET absent : clé temporaire, tout le monde sera déconnecté au prochain redémarrage.");
            secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        } else {
            byte[] octets = secret.trim().getBytes(StandardCharsets.UTF_8);
            if (octets.length < 32) {
                throw new IllegalStateException("JWT_SECRET doit contenir au moins 32 caractères");
            }
            secretKey = Keys.hmacShaKeyFor(octets);
        }
    }

    public String generateToken(CompteConnecte.Type type, String email) {
        return Jwts.builder()
                .setSubject(email)
                .claim(TYPE, type.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    /** Lève une exception si le token est faux ou expiré. */
    public Identite validateToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return new Identite(CompteConnecte.Type.valueOf(claims.get(TYPE, String.class)), claims.getSubject());
    }
}
