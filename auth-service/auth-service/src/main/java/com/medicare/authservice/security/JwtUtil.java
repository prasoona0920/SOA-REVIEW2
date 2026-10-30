package com.medicare.authservice.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
@Component
public class JwtUtil {
 private final String secret="MediCareReview2JwtSecretKey-ChangeThis-AtLeast32Chars";
 private SecretKey key(){return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public String generate(String username,String role){
  return Jwts.builder().subject(username).claim("role",role).issuedAt(new Date())
   .expiration(new Date(System.currentTimeMillis()+86400000)).signWith(key()).compact();
 }
}
