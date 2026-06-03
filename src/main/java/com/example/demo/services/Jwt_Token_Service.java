package com.example.demo.services;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class Jwt_Token_Service
{
    private static final String SECRET = "MySuperSecretKeyForTripSplitApplication123456789";

    private SecretKey getSignKey()
    {
        return Keys.hmacShaKeyFor(
                SECRET.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String userId)
    {
        return Jwts.builder()
                .subject(userId)
                .signWith(getSignKey())
                .compact();
    }

    public String extractUserId(String token)
    {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}