package com.fsb.projet1.services;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final String SECRET =
            "my-super-secret-key-my-super-secret-key";
// SecretKey هي اللي باش نستعملوها في signing و verification.
    private final SecretKey secretKey =
            Keys.hmacShaKeyFor(SECRET.getBytes());
//htha jwt ychdni 1h
public String generateAccessToken(String email,String role){
    //String token = jwtService.generateToken("livreur@gmail.com");
    return Jwts.builder().subject(email)
    .claim("role",role)
    .issuedAt(new Date())
    .expiration(new Date(System.currentTimeMillis()+3600000))
    .signWith(secretKey)
    .compact();
    //resultat xxxxx.yyyyy.zzzzz
    //res du token eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbi...
}
//ychd token 7 jours
public String generateRefreshToken(String username) {

    return Jwts.builder()
            .subject(username)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 604800000))
            .signWith(secretKey)
            .compact();
}
public String ExtractEmail(String token){
    //payload fih subject eli hwa fih email
    return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload().getSubject();
}
public String extractRole(String token) {

    return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .get("role", String.class);
}

        }
