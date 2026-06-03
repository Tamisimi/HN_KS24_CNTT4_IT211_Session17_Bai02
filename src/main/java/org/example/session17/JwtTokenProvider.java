package org.example.session17;

import org.springframework.security.core.userdetails.UserDetails;

public class JwtTokenProvider {
    public String getUsernameFromJWT(String jwt) {
        return jwt;
    }

    public boolean validateToken(String jwt, UserDetails userDetails) {
        return false;
    }
}
