package com.fsb.projet1.services;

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
public String generateToken(String email){
    //String token = jwtService.generateToken("livreur@gmail.com");
    return Jwts.builder().setSubject(email).signWith(secretKey).compact();
    //resultat xxxxx.yyyyy.zzzzz
    //res du token eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbi...
}
public String ExtractEmail(String token){
    //payload fih subject eli hwa fih email
    return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload().getSubject();
}

        }
