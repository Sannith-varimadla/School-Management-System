package schoolPROJECT;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTtokenGenerationClass {

    private final String SECRET = "mysecretkeymysecretkeymysecretkey123456";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username,String role) {			//add String role for role based token generation
        return Jwts.builder()
                .setSubject(username)
                                        .claim("role",role)				//add this for role based token generation
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key)
                .compact();
    }

    public Claims validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)   // ✅ correct key
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
}