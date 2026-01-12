////package com.example.demo.security;
////
////
////import java.security.Key;
////import java.util.Date;
////
////import org.springframework.stereotype.Component;
////
////import io.jsonwebtoken.Jwts;
////import io.jsonwebtoken.SignatureAlgorithm;
////import io.jsonwebtoken.security.Keys;
////
////@Component
////public class JwtUtil {
////
////    private static final String SECRET =
////        "Inventory-super-secure-secret-key-123456";
////
////    private final Key key =
////        Keys.hmacShaKeyFor(SECRET.getBytes());
////
////    public String generateToken(String username) {
////        return Jwts.builder()
////                .setSubject(username)
////                .setIssuedAt(new Date())
////                .setExpiration(
////                    new Date(System.currentTimeMillis() + 86400000)
////                )
////                .signWith(key, SignatureAlgorithm.HS256)
////                .compact();
////    }
////
////    public String extractUsername(String token) {
////        return Jwts.parserBuilder()
////                .setSigningKey(key)
////                .build()
////                .parseClaimsJws(token)
////                .getBody()
////                .getSubject();
////    }
////}
//
//
//
//package com.example.demo.security;
//
//import java.security.Key;
//import java.util.Date;
//
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//
//@Component
//public class JwtUtil {
//
//    // ✅ Secret key (must be at least 32 characters)
//    private static final String SECRET =
//            "Inventory-super-secure-secret-key-123456";
//
//    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
//
//    // ==========================
//    // Generate JWT Token
//    // ==========================
//    public String generateToken(String username) {
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(
//                        new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24) // 24 hours
//                )
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // ==========================
//    // Extract Username from Token
//    // ==========================
//    public String extractUsername(String token) {
//        return extractAllClaims(token).getSubject();
//    }
//
//    // ==========================
//    // Extract Expiration Date
//    // ==========================
//    public Date extractExpiration(String token) {
//        return extractAllClaims(token).getExpiration();
//    }
//
//    // ==========================
//    // Validate Token (🔥 THIS FIXES YOUR ERROR)
//    // ==========================
//    public boolean validateToken(String token, UserDetails userDetails) {
//        final String username = extractUsername(token);
//        return (username.equals(userDetails.getUsername())
//                && !isTokenExpired(token));
//    }
//
//    // ==========================
//    // Check Token Expiry
//    // ==========================
//    private boolean isTokenExpired(String token) {
//        return extractExpiration(token).before(new Date());
//    }
//
//    // ==========================
//    // Parse Claims
//    // ==========================
//    private Claims extractAllClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//}



package com.example.demo.security;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final String SECRET =
            "Inventory-super-secure-secret-key-123456";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)
                )
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
