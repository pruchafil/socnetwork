package me.pruchafil.socnetwork.provider;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class JwtProvider {
    private String jwtSecret;

    public String getJwtSecret() {
        return jwtSecret;
    }

    @Value("${jwt.secret.jwt_secret_key}")
    public void setJwtSecret(String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }

    public String generateToken(String username, List<String> roles) {
        return Jwts.builder()
                .setClaims(new HashMap<>(Map.of("roles", roles)))
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                .signWith(SignatureAlgorithm.HS256, jwtSecret)
                .compact();
    }

    public Boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret)
                    .parseClaimsJws(token.replaceFirst("Bearer ", ""));

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return getClaimsFromToken(token.replaceFirst("Bearer ", "")).getSubject();
    }

    public List<String> getRolesFromToken(String token) {
        token = token.replaceFirst("Bearer ", "");

        if (validateToken(token)) {
            //noinspection unchecked
            return (List<String>)getClaimsFromToken(token).get("roles");
        }

        return List.of();
    }

    public Claims getClaimsFromToken(String token) {
        return Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody();
    }
}
