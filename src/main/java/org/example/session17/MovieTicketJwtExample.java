package org.example.session17;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MovieTicketJwtExample {

    public static void main(String[] args) {

        //Tạo Secret Key
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        //Định nghĩa claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", 123L);
        claims.put("roles", "USER");

        //Thiết lập thời gian
        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600 * 1000); // 1 giờ

        //Tạo JWT
        String jwtToken = Jwts.builder()
                .setClaims(claims)
                .setSubject("user@movieticket.com")
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        System.out.println("Generated JWT: " + jwtToken);

        // SỬA LỖI
        try {
            // Parse và verify JWT bằng cùng 1 key
            Claims body = Jwts.parser()
                    .setSigningKey(key)          // Dùng cùng key khi tạo
                    .build()
                    .parseClaimsJws(jwtToken)
                    .getBody();

            System.out.println("\nJWT is valid and verified!");

            System.out.println("Subject: " + body.getSubject());
            System.out.println("User ID: " + body.get("userId"));
            System.out.println("Roles: " + body.get("roles"));

        } catch (Exception e) {
            System.err.println("Invalid JWT: " + e.getMessage());
        }
    }
}