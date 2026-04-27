package com.jwtAuth.secureapi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET =
            "subratoghoshsecurejwtsecretkey241298";

    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    /**
    * 1000 * 60 * 10   This calculates 10 minutes in milliseconds.
    * 1000 = 1 second = 1000 ms
    * 1000 * 60 = 1 minute
    * 1000 * 60 * 10 = 10 minutes = 600000 milliseconds
    * System.currentTimeMillis() + 600000
    * */

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 10)
                )
                .signWith(key)
                .compact();
    }

    public String extractUsername(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
}