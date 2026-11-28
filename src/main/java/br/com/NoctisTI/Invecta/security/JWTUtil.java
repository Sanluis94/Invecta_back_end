package br.com.NoctisTI.Invecta.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

@Component
public class JWTUtil {
    private static final Duration LIFETIME = Duration.ofHours(1);
    private final Key signingKey;
    private final JwtParser parser;

    public JWTUtil(@Value("${INVECTA_JWT_KEY}") String base64Key) {
        try {
            signingKey = Keys.hmacShaKeyFor(Base64.getDecoder().decode(base64Key));
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException("INVECTA_JWT_KEY must be a Base64-encoded signing key of at least 32 bytes");
        }
        parser = Jwts.parserBuilder().setSigningKey(signingKey).build();
    }

    public String generateToken(String email) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plus(LIFETIME)))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return parser.parseClaimsJws(token).getBody().getSubject();
    }
}
