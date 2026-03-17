package com.simpleorder.auth_service.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.*;
import java.util.*;
@Component
public class jwtFilter {
    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(String userName, String role){
        Map<String, Object> claims=new HashMap<>();
        claims.put("role", role);
        return createToken(claims, userName);
    }

    public String createToken(Map<String, Object> claims, String userName){
        return Jwts.builder()
                .claims(claims)
                .subject(userName)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)) // 30 min expiry
                .signWith(getSignKey())
                .compact();
    }
    public Key getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
