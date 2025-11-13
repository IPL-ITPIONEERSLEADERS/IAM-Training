package lab2.oauth2;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
 
import javax.crypto.SecretKey;
import java.util.*;
 
public class JwtService {
    // ⚠️ In production: use strong key from env/config
    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_MS = 3600_000; // 1 hour
 
    public static String generateToken(String username, Set<String> roles) {
        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(SECRET_KEY)
                .compact();
    }
 
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
 
    public static void main(String[] args) {
        // Simulate login
        String token = generateToken("bob", Set.of("admin"));
        System.out.println("✅ Generated JWT:\n" + token);
 
        // Validate
        try {
            Claims claims = parseToken(token);
            System.out.println(claims);
            System.out.println("✅ Valid token. Subject: " + claims.getSubject());
            System.out.println("Roles: " + claims.get("roles"));
        } catch (JwtException e) {
            System.out.println("❌ Invalid token: " + e.getMessage());
        }
    }
}