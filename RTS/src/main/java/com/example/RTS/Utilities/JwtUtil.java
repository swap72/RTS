package com.example.RTS.Utilities;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET = "THIS_IS_MY_SUPER_SECURE_SECRET_KEY_1234567890";

    public static String generateToken() {
        return Jwts.builder()
                .setSubject("middleman-api")
                .setIssuer("RTS")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 60_000 * 30)) // 30 mins
                .signWith(SignatureAlgorithm.HS256, SECRET.getBytes())
                .compact();
    }

    public static void validate(String token) {
        Jwts.parserBuilder()
                .setSigningKey(SECRET.getBytes())
                .build()
                .parseClaimsJws(token); // ✔ NOW IT WORKS
    }

}
