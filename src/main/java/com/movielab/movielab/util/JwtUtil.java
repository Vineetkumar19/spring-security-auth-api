package com.movielab.movielab.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

import static java.security.KeyRep.Type.SECRET;

@Component
public class JwtUtil {

  private static final String SECRET = "CHANGE_ME_SET_JWT_SECRET_ENV";
  private static final long EXPIRATION = 1000 * 60 * 60 * 24;
  private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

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
