package com.movielab.movielab.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

  private static final long EXPIRATION = 1000 * 60 * 60 * 24;
  private final Key key;

  // The signing secret comes from the JWT_SECRET environment variable (see application.properties).
  public JwtUtil(@Value("${jwt.secret}") String secret) {
      if (secret == null || secret.getBytes().length < 32) {
          throw new IllegalStateException("Set the JWT_SECRET environment variable (at least 32 characters).");
      }
      this.key = Keys.hmacShaKeyFor(secret.getBytes());
  }

  public String generateToken(String email, String role){
      return Jwts.builder()
              .setSubject(email)
              .claim("role", role)
              .setIssuedAt(new Date())
              .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION))
              .signWith(key, SignatureAlgorithm.HS256)
              .compact();
  }

  public String extractEmail(String token){

      return Jwts.parserBuilder()
              .setSigningKey(key)
              .build()
              .parseClaimsJws(token)
              .getBody()
              .getSubject();
  }

    public Date extractExpiration(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
    }

    public boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, String email) {

        return extractEmail(token).equals(email)
                && !isTokenExpired(token);
    }

    public String extractRole(String token){
      return Jwts.parserBuilder()
              .setSigningKey(key)
              .build()
              .parseClaimsJws(token)
              .getBody()
              .get("role", String.class);
    }

}
